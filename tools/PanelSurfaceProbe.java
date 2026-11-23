import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import javax.imageio.ImageIO;

/** Measure the contiguous archive panel and its fixed header in a native FOV capture. */
class PanelSurfaceProbe {
    record Surface(int count, int left, int top, int right, int bottom) {}

    static int dominantSurfaceColor(int[] pixels) {
        var counts = new HashMap<Integer, Integer>();
        for (int argb : pixels) {
            int rgb = argb & 0xffffff;
            int r = rgb >> 16, g = (rgb >> 8) & 255, b = rgb & 255;
            if ((argb >>> 24) >= 250 && r >= 8 && g > r && b > g && b < 128)
                counts.merge(rgb, 1, Integer::sum);
        }
        return counts.entrySet().stream().max(java.util.Map.Entry.comparingByValue())
                .map(java.util.Map.Entry::getKey).orElse(0);
    }

    static int enqueue(int at, boolean[] available, int[] queue, int tail) {
        if (available[at]) {
            available[at] = false;
            queue[tail++] = at;
        }
        return tail;
    }

    static Surface mainSurface(int[] pixels, int width, int color) {
        // The metalwork and the smaller Stage console can share the window's exact color.
        boolean[] available = new boolean[pixels.length];
        for (int i = 0; i < pixels.length; i++)
            available[i] = (pixels[i] >>> 24) >= 250 && (pixels[i] & 0xffffff) == color;
        int[] queue = new int[pixels.length];
        Surface largest = new Surface(0, 0, 0, 0, 0);
        for (int i = 0; i < pixels.length; i++) {
            if (!available[i]) continue;
            int tail = enqueue(i, available, queue, 0);
            int left = width, right = 0, top = i / width, bottom = top;
            for (int head = 0; head < tail; head++) {
                int at = queue[head], x = at % width;
                left = Math.min(left, x);
                right = Math.max(right, x);
                bottom = Math.max(bottom, at / width);
                if (x > 0) tail = enqueue(at - 1, available, queue, tail);
                if (x + 1 < width) tail = enqueue(at + 1, available, queue, tail);
                if (at >= width) tail = enqueue(at - width, available, queue, tail);
                if (at + width < pixels.length) tail = enqueue(at + width, available, queue, tail);
            }
            if (tail > largest.count()) largest = new Surface(tail, left, top, right, bottom);
        }
        return largest;
    }

    public static void main(String[] args) throws Exception {
        BufferedImage image = ImageIO.read(new File(args[0]));
        if (image == null) throw new IllegalArgumentException("Not a readable image");
        int width = image.getWidth(), height = image.getHeight();
        int[] pixels = image.getRGB(0, 0, width, height, null, 0, width);
        int color = args.length > 1 ? Integer.parseInt(args[1], 16) : dominantSurfaceColor(pixels);
        Surface surface = mainSurface(pixels, width, color);
        // The title sits above the action row, inside the left half of the main window.
        int left = surface.left() + (surface.right() - surface.left()) / 50;
        int top = surface.top() + (surface.bottom() - surface.top()) / 50;
        int right = (surface.left() + surface.right()) / 2;
        int bottom = surface.top() + (surface.bottom() - surface.top()) / 10;
        if (args.length == 6) {
            left = Integer.parseInt(args[2]);
            top = Integer.parseInt(args[3]);
            right = Integer.parseInt(args[4]);
            bottom = Integer.parseInt(args[5]);
        }
        int header = 0;
        for (int y = top; y <= Math.min(bottom, height - 1); y++) {
            for (int x = left; x <= Math.min(right, width - 1); x++) {
                int rgb = pixels[y * width + x];
                if (((rgb >> 16) & 255) > 160 && ((rgb >> 8) & 255) > 160 && (rgb & 255) > 160) header++;
            }
        }
        System.out.printf("{\"width\":%d,\"height\":%d,\"color\":\"%06x\",\"pixels\":%d,"
                        + "\"headerBounds\":[%d,%d,%d,%d],\"headerPixels\":%d}%n",
                width, height, color, surface.count(), left, top, right, bottom, header);
    }
}
