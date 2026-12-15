from math import gcd

n,k=map(int,input().split())
a=[]
b=[]
for i in range(10**(k-1),10**k):
    if(len(b)==10):
        a.append(b)
        b=[]
    if(gcd(i,n)==1): b.append(i)
if len(b)>0: a.append(b)
for i in range(len(a)):
    for j in range(len(a[i])):
        print(a[i][j],end=" ")
    print()
