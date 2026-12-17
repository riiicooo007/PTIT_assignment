from math import gcd


class PhanSo:
    def __init__(self,tu,mau):
        self.tu=tu
        self.mau=mau
    def __str__(A):
        a=gcd(A.tu,A.mau)
        return f"{A.tu//a}/{A.mau//a}"
if __name__ == '__main__':
    a=PhanSo(*map(int,input().split()))
    print(a)
