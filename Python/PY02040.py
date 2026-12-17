M=[]
n=int(input())
for _ in range(n):
    a=[*map(int,input().split())]
    M.append(a)
tren=0
duoi=0
for i in range(n):
    for j in range(n):
        if i+1+j+1<n+1: tren+=M[i][j]
        elif i+1+j+1>n+1: duoi+=M[i][j]
o=abs(tren-duoi)
print(f"YES\n{o}" if o<=int(input()) else f"NO\n{o}")
