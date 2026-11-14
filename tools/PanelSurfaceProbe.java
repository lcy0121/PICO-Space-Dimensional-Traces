import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import javax.imageio.ImageIO;

/** Read-only FOV image statistics; uses the already required host JDK, no image dependency. */
class PanelSurfaceProbe {
    public static void main(String[] args) throws Exception {
        BufferedImage image=ImageIO.read(new File(args[0]));
        if(image==null) throw new IllegalArgumentException("Not a readable image");
        var counts=new HashMap<Integer,Integer>();
        Integer requested=args.length>1?Integer.parseInt(args[1],16):null;
        for(int y=0;y<image.getHeight();y++) for(int x=0;x<image.getWidth();x++) {
            int argb=image.getRGB(x,y),rgb=argb&0xffffff;
            if((argb>>>24)<250) continue;
            int r=(rgb>>>16)&255,g=(rgb>>>8)&255,b=rgb&255;
            if(requested!=null ? rgb==requested : r>=8 && g>r && b>g && b<128)
                counts.merge(rgb,1,Integer::sum);
        }
        int color=requested==null?counts.entrySet().stream().max(java.util.Map.Entry.comparingByValue()).map(java.util.Map.Entry::getKey).orElse(0):requested;
        int minX=image.getWidth(),minY=image.getHeight(),maxX=-1,maxY=-1,header=0;
        for(int y=0;y<image.getHeight();y++) for(int x=0;x<image.getWidth();x++)
            if((image.getRGB(x,y)&0xffffff)==color) { minX=Math.min(minX,x);minY=Math.min(minY,y);maxX=Math.max(maxX,x);maxY=Math.max(maxY,y); }
        if(maxX>=minX) for(int y=minY;y<minY+(maxY-minY+1)/5;y++) for(int x=minX;x<=maxX;x++) {
            int rgb=image.getRGB(x,y),r=(rgb>>>16)&255,g=(rgb>>>8)&255,b=rgb&255;
            if(Math.min(r,Math.min(g,b))>160) header++;
        }
        System.out.printf("{\"width\":%d,\"height\":%d,\"color\":\"%06x\",\"pixels\":%d,\"headerPixels\":%d}%n",image.getWidth(),image.getHeight(),color,counts.getOrDefault(color,0),header);
    }
}
