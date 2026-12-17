
def sortt(m):
    for key in m.keys():
        for key2,value2 in m.items():
            if key<key2 and m[key]>m[key2]:
                m[key],m[key2]=m[key2],m[key]
    return m
def isPrime(a):
    for _ in range(2,int(a**0.5)+1):
        if a%_==0: return False
    return a>=2
n=int(input())
A=[*map(int,input().split())]
m={}

for i in range(len(A)):
    if isPrime(A[i]): m.setdefault(i,A[i])
M = sortt(m)
for i in range(len(A)):
    if i not in M:
        print(A[i],end=" ")
    elif i in M:
        print(M[i],end=" ")
