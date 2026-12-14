from math import log, ceil

t = int(input())
for _ in range(t):
    N,X,M=map(float,input().split())
    k=ceil(log(M/N)/log(1+X/100))
    print(k)
