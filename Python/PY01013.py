from math import gcd

def isprime(a):
    for i in range(2,int(a**0.5+1)):
        if a%i==0: return False
    return a>=2

def dcm(n):
    k=0
    while n:
        k+=n%10;
        n//=10
    return k

t=int(input())
for _ in range(t):
    a,b=map(int,input().split())
    print("YES" if isprime(dcm(gcd(a,b))) else "NO")
