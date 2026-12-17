class Complex:
    def __init__(self,thuc,ao):
        self.thuc=thuc
        self.ao=ao
    def cong(self,b):
        return Complex(self.thuc+b.thuc,self.ao+b.ao)

    def nhan(self,b):
        return Complex(self.thuc*b.thuc-self.ao*b.ao,self.thuc*b.ao+self.ao*b.thuc)
    def inn(self):
        return f"{self.thuc} + {self.ao}i" if self.ao>=0 else f"{self.thuc} - {-self.ao}i"

if __name__ == '__main__':
    for _ in range(int(input())):
        K=[int(x) for x in input().split()]
        A = Complex(K[0], K[1])
        B = Complex(K[2], K[3])
        C=(A.cong(B)).nhan(A)
        D=(A.cong(B)).nhan(A.cong(B))
        print(f"{C.inn()}, {D.inn()}")
