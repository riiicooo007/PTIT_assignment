t=int(input())
for _ in range(t):
    n=int(input())
    k=1000
    while k>0 and n%7!=0:
        k-=1
        n=n+int(str(n)[::-1])
    if n%7==0: print(n)
    else: print(-1)
