class Point:
    def __init__(self,x,y):
        self.x=x
        self.y=y
    def dodai(self,b):
        k=self.x-b.x
        h=self.y-b.y
        return (k**2+h**2)**0.5
class Triangle:
    def __init__(self,A,B,C):
        # print(0)
        self.A=A
        self.B=B
        self.C=C
    def check(self):
        # print(1)
        AB=Point(self.A.x-self.B.x,self.A.y-self.B.y)
        AC=Point(self.A.x-self.C.x,self.A.y-self.C.y)
        return abs(AB.x*AC.y-AB.y*AC.x)>1e-9

    def perimeter(self):
        # print(2)
        self.c = self.A.dodai(self.B)
        self.b = self.A.dodai(self.C)
        self.a = self.C.dodai(self.B)
        return f"{self.a+self.b+self.c:.3f}"
    def area(self):
        # print(3)
        self.c = self.A.dodai(self.B)
        self.b = self.A.dodai(self.C)
        self.a = self.C.dodai(self.B)
        return f"{1/4*((self.a+self.b+self.c)*(-self.a+self.b+self.c)*(self.a-self.b+self.c)*(self.a+self.b-self.c))**0.5:.2f}"

if __name__ == '__main__':
    import sys
    K=[float(x) for x in sys.stdin.read().split()]
    t=int(K[0])
    # print(K)
    for tt in range(1,6*t+1,6):
        H=Triangle(Point(K[tt],K[tt+1]),Point(K[tt+2],K[tt+3]),Point(K[tt+4],K[tt+5]))
        print(H.perimeter() if H.check() else "INVALID")
