from math import gcd

n=int(input())
A=[*map(int,input().split())]
N=sorted(A)
for i in range(n-1):
    for j in range(i+1,n):
        if gcd(N[i],N[j])==1:
            print(N[i],N[j])
