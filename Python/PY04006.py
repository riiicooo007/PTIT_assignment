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
        self.c = self.A.dodai(self.B)
        self.b = self.A.dodai(self.C)
        self.a = self.C.dodai(self.B)
        a=self.a
        b=self.b
        c=self.c
        return a+b>c and a+c>b and c+b>a

    def perimeter(self):
        # print(2)
        self.c = self.A.dodai(self.B)
        self.b = self.A.dodai(self.C)
        self.a = self.C.dodai(self.B)
        return f"{self.a+self.b+self.c:.3f}"
    def area(self):
        # print(3)

        return f"{1/4*((self.a+self.b+self.c)*(-self.a+self.b+self.c)*(self.a-self.b+self.c)*(self.a+self.b-self.c))**0.5:.2f}"

if __name__ == '__main__':
    import sys
    K=[float(x) for x in sys.stdin.read().split()]
    t=int(K[0])
    # print(K)
    for tt in range(1,6*t+1,6):
        H=Triangle(Point(K[tt],K[tt+1]),Point(K[tt+2],K[tt+3]),Point(K[tt+4],K[tt+5]))
        print(H.area() if H.check() else "INVALID")
