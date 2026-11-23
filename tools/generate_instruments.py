"""Bake the optical chamber and coordinate comparator in metres (front = +Z)."""
from math import cos, sin, pi
from pathlib import Path

from generate_observatory import write_glb

OUT = Path(__file__).resolve().parents[1] / "app/src/main/assets/models"
IRON = (74, 77, 80)
GRAPHITE = (44, 48, 53)
BRASS = (193, 159, 103)
GOLD = (232, 204, 152)
DARK = (22, 25, 30)


def tint(rgb, factor):
    return tuple(min(255, v * factor) for v in rgb)


class Casting:
    def __init__(self):
        self.points = []
        self.colors = []
        self.indices = []

    def face(self, points, colors):
        start = len(self.points)
        self.points.extend(points)
        for rgb in colors:
            linear = [((c/255+.055)/1.055)**2.4 if c > 10.31475 else c/3294.6 for c in rgb]
            self.colors.append(tuple(round(c*65535) for c in linear) + (65535,))
        for i in range(1, len(points)-1):
            self.indices.extend((start, start+i, start+i+1))

    def profile(self, rings, palette, cap=True):
        """Join concentric contours with facets. Upper left edges catch the station light."""
        for outer, inner, color in zip(rings, rings[1:], palette):
            for i, a in enumerate(outer):
                j = (i+1) % len(outer)
                b = outer[j]
                dx, dy = b[0]-a[0], b[1]-a[1]
                length = (dx*dx+dy*dy)**.5
                shade = .83 + .33*(dy+.8*dx)/length
                self.face((a,b,inner[j],inner[i]), [tint(color,shade)]*4)
        if cap:
            contour = rings[-1]
            mid = sum(v[1] for v in contour)/len(contour)
            span = max(v[1] for v in contour)-min(v[1] for v in contour)
            self.face(contour,[tint(palette[-1],1+.22*(v[1]-mid)/span) for v in contour])

    def plate(self,x,y,w,h,z,cut,color,depth=.025,bevel=.009):
        def outline(inset,level):
            a,b=w/2-inset,h/2-inset
            c=max(.001,min(cut-inset*.4,a*.85,b*.85))
            return [(x+u,y+v,level) for u,v in
                    ((-a+c,-b),(a-c,-b),(a,-b+c),(a,b-c),(a-c,b),(-a+c,b),(-a,b-c),(-a,-b+c))]
        self.profile([outline(0,z-depth),outline(0,z-bevel),outline(bevel,z)],
                     [tint(color,.53),color])

    def round(self,x,y,r,z,profile,colors,n=48,phase=0):
        rings=[[(x+r*radius*cos(2*pi*i/n+phase),y+r*radius*sin(2*pi*i/n+phase),z+height)
                for i in range(n)] for radius,height in profile]
        self.profile(rings,colors)

    def strip(self,x,y,length,width,angle,z,color):
        dx,dy=cos(angle)*length/2,sin(angle)*length/2
        wx,wy=-sin(angle)*width/2,cos(angle)*width/2
        self.face([(x-dx-wx,y-dy-wy,z),(x+dx-wx,y+dy-wy,z),
                   (x+dx+wx,y+dy+wy,z),(x-dx+wx,y-dy+wy,z)], [color]*4)

    def screw(self,x,y,z,r):
        self.round(x,y,r,z,[(1,-.004),(.95,0),(.72,.003),(.57,.002)],
                   [DARK,IRON,(115,111,101)],16)
        self.round(x,y,r*.38,z+.003,[(1,0),(.77,-.001)], [DARK],6,pi/6)

    def save(self,name):
        write_glb(OUT/(name+".glb"), self.points, self.indices, self.colors,len(self.indices))


def optical_chamber():
    m=Casting()
    m.plate(0,0,2.50,2.18,-.085,.22,IRON,.14,.045)
    m.plate(0,0,2.42,2.10,-.06,.19,BRASS,.024,.012)
    m.plate(0,0,2.38,2.06,-.038,.17,GRAPHITE,.03,.018)
    m.plate(0,0,2.13,1.93,-.021,.13,(22,34,42),.035,.025)
    # Tangential arc segments mark the graduated rim of the dark observation cavity.
    for i in range(112):
        a=2*pi*i/112
        x,y=1.05*cos(a),.924*sin(a)
        m.strip(x,y,.049 if i%7==0 else .019,.006,a,-.013,BRASS if i%7==0 else IRON)
    for s in (-1,1):
        m.plate(s*1.139,0,.096,1.55,-.006,.04,DARK)
        for i in range(15):
            m.plate(s*1.139,(i-7)*.09,.072,.04,.014,.013,IRON,.021,.006)
        for t in (-1,1):m.screw(s*1.127,t*.898,-.012,.036)
    m.save('optical_chamber')


def comparator():
    m=Casting()
    m.plate(0,0,1.82,1.82,-.062,.085,GRAPHITE,.103,.022)
    m.plate(0,0,1.796,1.796,-.048,.068,IRON,.023,.012)
    m.plate(0,0,1.727,1.727,-.038,.036,BRASS,.018,.009)
    m.plate(0,0,1.693,1.693,-.029,.022,DARK,.014,.004)
    for side in (-1,1):
        for i in range(-16,17):
            col=GOLD if i%4==0 else (146,137,120)
            length=.024 if i%4==0 else .011
            m.strip(i*.05,side*.873,length,.005,pi/2,-.046,col)
            m.strip(side*.873,i*.05,length,.005,0,-.046,col)
        for y in (-.84,.84):m.screw(side*.849,y,-.035,.021)
    m.save('coordinate_comparator')


if __name__=='__main__':
    optical_chamber()
    comparator()
