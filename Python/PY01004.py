def gcd( a, b):
    while b:
        a,b=b,a%b
    return a

def check(a):
    for i in range(2,int(a**0.5)+1):
        if a%i==0:
            return False
    return a>=2

t=int(input())
for _ in range(t):
    n=int(input())
    a=0
    for i in range(n):
        if gcd(i,n)==1:
            a+=1
    print("YES" if check(a) else "NO")
