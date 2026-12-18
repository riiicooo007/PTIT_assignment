from itertools import groupby

n=int(input())
A=[*map(float,input().split())]
N=sorted(A)
tong=0
dem=0
min=N[0]
max=N[-1]
for diem,so in groupby(N):
    if diem!=min and diem!=max:

        so=list(so)
        dem+=len(so)
        tong+=diem*len(so)
print(f"{tong/dem:.2f}")
