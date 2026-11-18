"""Bake the orbital observatory as one static, vertex-painted glTF mesh (metres, Y up)."""
import json
import math
import random
import struct
import zlib
from pathlib import Path

from math import cos, sin, pi, sqrt, exp

OUT = Path(__file__).resolve().parents[1] / "app/src/main/assets/models/observatory.glb"
rng = random.Random(81302)
vertices, indices, colors = [], [], []
hull_start = 0
TAU = 2*pi


def mix(a, b, k):
    k = max(0, min(1, k))
    return tuple(x+(y-x)*k for x,y in zip(a,b))


def vertex(p, c):
    vertices.append(p)
    # Authored palette is sRGB. glTF COLOR_0 is linear.
    colors.append(tuple(round(65535*((max(0,min(v,255))/255+0.055)/1.055)**2.4)
                        if v>10.31475 else round(65535*max(0,v)/3294.6) for v in c)+(65535,))
    return len(vertices)-1


def quad(a,b,c,d,color):
    n = len(vertices)
    for p in (a,b,c,d): vertex(p,color)
    indices.extend((n,n+1,n+2,n,n+2,n+3))


def surface(nx,ny,sample):
    start = len(vertices)
    for j in range(ny+1):
        for i in range(nx+1): vertex(*sample(i/nx,j/ny))
    for j in range(ny):
        for i in range(nx):
            a = start+j*(nx+1)+i
            indices.extend((a,a+1,a+nx+2,a,a+nx+2,a+nx+1))


def sphere(u,v):
    a, b = TAU*u, pi*(v-.5)
    return (cos(b)*sin(a),sin(b),-cos(b)*cos(a))


def sky(u,v):
    x,y,z = sphere(u,v)
    dust = y-.24+.31*x+.12*sin(2.7*z+3*x)
    filaments = .5+.5*sin(11*x+5*z+3*sin(6*y-8*z)+1.4*sin(17*z+4*x))
    mist = exp(-15*dust*dust) * (.3+.7*filaments)
    return (39*x,1.5+39*y,39*z),mix((9,11,20),(81,73,77),mist)


def starfield():
    surface(120,48,sky)
    for i in range(1700):
        x,y,z = sphere(rng.random(), .5+math.asin(rng.uniform(-1,1))/pi)
        p=(36*x,1.5+36*y,36*z)
        r=.013+rng.random()**5*.076
        # The tangent basis keeps stars visible around the full viewing sphere.
        t=(cos(math.atan2(x,-z)),0,sin(math.atan2(x,-z)))
        b=(y*t[2],-sqrt(x*x+z*z),-y*t[0])
        def corner(a,h):
            return tuple(p[k]+r*(a*t[k]+h*b[k]) for k in range(3))
        tint=mix((163,178,197),(250,224,182),rng.random())
        quad(corner(-1,0),corner(0,1),corner(1,0),corner(0,-1),tint)


def gas_giant():
    # Offset from the board so its illuminated limb stays in the opening.
    center=(9.0,6.6,-23.0)
    radius=5.7
    def sample(u,v):
        x,y,z=sphere(u,v)
        lat=math.asin(y)
        eddy=.072*sin(4*x+2*z)+.030*sin(10*z+8*y+2*sin(5*x))
        # Closed, sheared storm nested within the equatorial belt.
        storm=exp(-((x+.24)/.28)**2-((y-.07)/.10)**2)*max(0,z)
        band=lat+eddy+.12*storm*sin(17*x+26*y)
        grain=.5+.5*sin(60*band+1.8*sin(13*x+11*z))
        ink=.5+.5*sin(15*band+1.7*sin(8*band))
        warm=mix((121,91,69),(248,219,164),.8*ink+.2*grain)
        day=max(0,-.87*x+.39*y+.29*z)
        base=mix((31,32,43),warm,day**.50)
        rim=(1-abs(z))**6*(.4+.6*day)
        return tuple(center[k]+radius*(x,y,z)[k] for k in range(3)),mix(base,(242,222,178),rim*.57)
    surface(192,100,sample)
    # Individually separated dusty bands; geometry passes behind and in front of the globe.
    r=6.65
    for i in range(36):
        width=rng.uniform(.025,.19)
        tint=mix((68,64,59),(233,200,140),rng.random())
        def ring(u,v):
            a=TAU*u; rad=r+width*v
            dx,dz=rad*cos(a),rad*sin(a)
            return (center[0]+dx,center[1]+.28*dx-.16*dz,center[2]+dz),tint
        surface(100,1,ring)
        r+=width+rng.uniform(.015,.07)


def polar(r,a,h):
    return r*sin(a),h,-r*cos(a)


def sector(r0,r1,a,b,y,h,color):
    lo=[polar(r,a0,y) for r,a0 in ((r0,a),(r1,a),(r1,b),(r0,b))]
    hi=[(x,Y+h,z) for x,Y,z in lo]
    quad(*hi,color)
    for j in range(4):
        k=(j+1)%4
        quad(lo[j],lo[k],hi[k],hi[j],mix(color,(14,14,19),.3+j*.09))


def station():
    # Layered annular deck with expansion gaps, inset rails and engraved markers.
    for i in range(72):
        a,b=TAU*i/72,TAU*(i+1)/72
        for ring,(r0,r1) in enumerate(((.02,2.6),(2.64,4.6),(4.65,6.7),(6.78,8.2))):
            tint=mix((37,36,40),(75,72,70),rng.random()*.8)
            sector(r0,r1,a+.001,b-.001,-.72,.12,tint)
            if ring in (1,3):
                sector(r1-.043,r1-.015,a+.004,b-.004,-.596,.009,(224,184,111))
        for j in range(4):
            ang=a+.012*j
            sector(3.97,4.10 if j else 4.26,ang,ang+.002,-.593,.005,(221,189,128))
    # Towers on the distant horizon, with terraces and irregular inhabited strips.
    for i in range(118):
        a=TAU*i/118; r=rng.uniform(14,25); w=rng.uniform(.010,.033)
        h=rng.uniform(1.7,4.8)+2.6*abs(sin(a))
        base=-5.2
        c=mix((32,31,37),(67,62,62),rng.random())
        sector(r,r+1.4,a-w,a+w,base,h+2.5,c)
        sector(r+.14,r+1.1,a-w*.72,a+w*.72,base+h+2.5,.45,c)
        for j in range(int((h+2.5)/.42)):
            if rng.random()<.76:
                sector(r-.025,r+.02,a-w*.84,a+w*rng.uniform(-.12,.8),base+.42*j,.048,
                       rng.choice(((219,180,118),(163,146,121),(118,123,133))))
    # An overhead orbital rail supported by segmented, sloping cantilevers.
    for i in range(64):
        a,b=TAU*i/64,TAU*(i+1)/64
        sector(8.5,9.0,a+.001,b-.001,5.78,.33,(98,90,83))
        sector(8.48,8.51,a+.008,b-.008,5.85,.045,(238,197,122))
        if i%4==2:
            for j in range(6):
                r=10.7-.38*j
                sector(r,r+.54,a-.015,a+.015,-.65+1.10*j,1.13,(66+j*5,64+j*5,65+j*5))
                sector(r-.015,r+.04,a-.012,a+.012,.18+1.10*j,.09,(223,177,96))


def girder(a,b,width,depth,color):
    """A rectangular beam with per-face lighting, independent of the runtime light budget."""
    delta=[v-u for u,v in zip(a,b)]
    norm=sqrt(sum(x*x for x in delta))
    axis=[x/norm for x in delta]
    horizontal=math.hypot(axis[0],axis[2])
    side=(axis[2]/horizontal,0,-axis[0]/horizontal) if horizontal>.001 else (1,0,0)
    up=(axis[1]*side[2],axis[2]*side[0]-axis[0]*side[2],-axis[1]*side[0])
    def face(p):
        return [tuple(p[k]+w*width*side[k]+h*depth*up[k] for k in range(3))
                for w,h in ((-1,-1),(1,-1),(1,1),(-1,1))]
    start,end=face(a),face(b)
    for i,shade in enumerate((.38,.18,.0,.29)):
        j=(i+1)%4
        quad(start[i],start[j],end[j],end[i],mix(color,(12,13,18),shade))
    quad(*start,color)
    quad(*end,color)


def gantries():
    # Two rings of maintenance galleries: exposed trusses, braces and warm marker lamps.
    for i in range(96):
        a,b=TAU*i/96,TAU*(i+1)/96
        for y in (-1.95,-1.23):
            girder(polar(9.8,a,y),polar(9.8,b,y),.08,.05,(120,108,91))
        girder(polar(9.8,a,-1.93),polar(9.8,b,-1.25),.036,.035,(162,140,104))
        if i%3==0:
            sector(9.66,9.70,a,a+.026,-1.23,.065,(255,177,88))
    for i in range(16):
        a=(i+.5)*TAU/16
        girder(polar(8.6,a,5.62),polar(10.5,a+.13,1.1),.12,.13,(113,109,109))
        girder(polar(8.6,a,5.62),polar(10.5,a-.13,1.1),.12,.13,(113,109,109))
        for j in range(4):
            y=2.1+.82*j
            r=10.46-.37*j
            span=.100-.021*j
            girder(polar(r,a-span,y),polar(r,a+span,y),.10,.045,(151,134,109))
        # Slender gilded arrises follow the load-bearing faces. Inlay is broken at each joint.
        for sign in (-1,1):
            p=polar(8.46,a+sign*.004,5.62)
            q=polar(10.36,a+sign*.134,1.1)
            girder(p,q,.014,.015,(235,200,137))
    # A partial orbital instrument above the horizon: two offset arcs and inset graduations.
    for i in range(180):
        a,b=TAU*i/180,TAU*(i+1)/180
        if i%45 in (0,1,2): continue
        def orbit(angle,r):
            return (r*sin(angle),4.25+2.15*sin(angle-.6),-r*cos(angle))
        girder(orbit(a,13.7),orbit(b,13.7),.022,.016,(194,159,106))
        girder(orbit(a,13.88),orbit(b,13.88),.010,.013,(124,107,88))
        if i%3==0:
            girder(orbit(a,13.72),orbit(a,14.10 if i%15==0 else 13.92),.024,.012,(209,178,125))
    # Outer annular retaining wall anchors the skyline in a continuous deep structure.
    for i in range(100):
        a,b=TAU*i/100,TAU*(i+1)/100
        sector(23,24,a,b,-18,14,(39,38,44))
        sector(23,24,a+.001,b-.001,-4.05,.18,(88,79,70))


def astrolabe():
    # Meridian dial suspended behind the archive stone: two interrupted races, inset graduations.
    def rim(r,a,z):
        return (-1.35+r*cos(a),1.36+r*sin(a),z+.22*r*cos(a))
    for i in range(144):
        a=TAU*i/144; b=TAU*(i+.91)/144
        if i%36 not in (0,1):
            girder(rim(.99,a,-3.60),rim(.99,b,-3.60),.010,.012,(208,183,134))
            girder(rim(.94,a,-3.63),rim(.94,b,-3.63),.004,.006,(189,144,80))
        girder(rim(1.02,a,-3.6),rim(1.10 if i%6==0 else 1.05,a,-3.6),.003,.004,
               (244,208,139) if i%6==0 else (163,145,117))
    # Massive split stone with weathered metal corner guards and two thin engraved rulers.
    for sign in (-1,1):
        x=-1.35+sign*.26
        girder((x,.55,-3.137),(x,2.15,-3.137),.009,.007,(174,144,102))
        for j in range(16):
            y=.60+.096*j
            girder((x,y,-3.137),(x-sign*(.062 if j%4==0 else .025),y,-3.137),
                   .004,.003,(186,159,119))


def hull_finish():
    """Tileable baked micro-detail: anodized plating, recessed service hatch, seams and fasteners."""
    width=256
    rows=bytearray()
    noise=random.Random(716)
    for y in range(width):
        rows.append(0)
        for x in range(width):
            v=217+noise.randrange(-7,8)+round(3*sin(y*.7))+round(4*sin(x*.23+y*.016))
            if x<3 or y<3: v-=57
            elif x<5 or y<5: v+=16
            if 23<x<106 and 30<y<117:
                edge=min(x-23,106-x,y-30,117-y)
                v+=-54 if edge<3 else 10 if edge<5 else -11
                if 35<x<90 and 87<y<105 and y%5<2: v-=38
            if (x%128-11)**2+(y%128-12)**2<8: v-=65
            if 164<x<195 and 221<y<230 and (x+y)%10<4: v-=48
            v=max(0,min(255,v))
            rows.extend((v,v,min(255,v+3)))
    def chunk(kind,data):
        return struct.pack(">I",len(data))+kind+data+struct.pack(">I",zlib.crc32(kind+data))
    return (b"\x89PNG\r\n\x1a\n"+chunk(b"IHDR",struct.pack(">IIBBBBB",width,width,8,2,0,0,0))+
            chunk(b"IDAT",zlib.compress(rows,9))+chunk(b"IEND",b""))


def write_glb():
    buf=bytearray(); views=[]; access=[]
    def stream(values,fmt,kind,component,**fields):
        while len(buf)%4: buf.append(0)
        offset=len(buf)
        for value in values: buf.extend(struct.pack("<"+fmt,*value))
        views.append(dict(buffer=0,byteOffset=offset,byteLength=len(buf)-offset))
        access.append(dict(bufferView=len(views)-1,componentType=component,count=len(values),type=kind,**fields))
    # Independent 16-bit index spaces avoid remapping shared color accessors in the OS 6.2 importer.
    primitives=[]
    total_vertices=0
    for first,last,painted in ((0,hull_start,False),(hull_start,len(indices),True)):
        for start in range(first,last,60000):
            local={}
            faces=[]
            for off in range(start,min(start+60000,last),3):
                tri=indices[off:off+3]
                a,b,c=(vertices[j] for j in tri)
                ab=[v-u for u,v in zip(a,b)]; ac=[v-u for u,v in zip(a,c)]
                normal=[ab[(k+1)%3]*ac[(k+2)%3]-ab[(k+2)%3]*ac[(k+1)%3] for k in range(3)]
                face=max(range(3),key=lambda k:abs(normal[k]))
                for raw in tri:
                    pt=vertices[raw]
                    uv=(pt[(face+1)%3]*.6,pt[(face+2)%3]*.6) if painted else (0,0)
                    item=(pt,colors[raw],uv)
                    faces.append((local.setdefault(item,len(local)),))
            pts,shades,uvs=zip(*local)
            total_vertices+=len(pts)
            axes=list(zip(*pts))
            attributes={"POSITION":len(access),"COLOR_0":len(access)+1}
            stream(pts,"fff","VEC3",5126,min=list(map(min,axes)),max=list(map(max,axes)))
            stream([tuple(v/65535 for v in rgba) for rgba in shades],"ffff","VEC4",5126)
            if painted:
                attributes["TEXCOORD_0"]=len(access)
                stream(uvs,"ff","VEC2",5126)
            primitives.append(dict(attributes=attributes,indices=len(access),material=int(painted)))
            stream(faces,"H","SCALAR",5123)
    while len(buf)%4: buf.append(0)
    tex=hull_finish()
    views.append(dict(buffer=0,byteOffset=len(buf),byteLength=len(tex)))
    buf.extend(tex)
    while len(buf)%4: buf.append(0)
    doc=dict(asset=dict(version="2.0"),scene=0,scenes=[dict(nodes=[0])],nodes=[dict(mesh=0)],
             meshes=[dict(primitives=primitives)],
             materials=[dict(doubleSided=True,extensions=dict(KHR_materials_unlit={})),
                        dict(doubleSided=True,extensions=dict(KHR_materials_unlit={}),
                             pbrMetallicRoughness=dict(baseColorTexture=dict(index=0)))],
             textures=[dict(source=0)],images=[dict(bufferView=len(views)-1,mimeType="image/png")],
             extensionsUsed=["KHR_materials_unlit"],buffers=[dict(byteLength=len(buf))],bufferViews=views,accessors=access)
    js=json.dumps(doc,separators=(",",":")).encode()
    js+=b" "*(-len(js)%4)
    OUT.write_bytes(struct.pack("<4sIIII",b"glTF",2,28+len(js)+len(buf),len(js),0x4e4f534a)+js+
                    struct.pack("<II",len(buf),0x004e4942)+buf)
    print(f"{total_vertices} vertices, {len(indices)//3} triangles, {OUT.stat().st_size} bytes")


if __name__=="__main__":
    starfield()
    gas_giant()
    hull_start=len(indices)
    station()
    gantries()
    astrolabe()
    write_glb()
