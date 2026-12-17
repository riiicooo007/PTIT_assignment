from math import gcd


class PhanSo:
    def __init__(self,tu,mau):
        self.tu=tu
        self.mau=mau
    def __str__(A):
        a=gcd(A.tu,A.mau)
        return f"{A.tu//a}/{A.mau//a}"
    def cong(self,b):
        self.tu=self.tu*b.mau+b.tu*self.mau
        self.mau=self.mau*b.mau
        return self
if __name__ == '__main__':
    k=list(input().split())
    a=PhanSo(int(k[0]),int(k[1]))
    b=PhanSo(int(k[2]),int(k[3]))
    print(a.cong(b))
