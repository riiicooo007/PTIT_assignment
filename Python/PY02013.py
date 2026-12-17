import sys
K=[*map(int,sys.stdin.read().split())]
for i in range(len(K)):
    if K[i]==0: break
    n=K[i]
    dem=1
    while n!=1:
        if n%2==0: n//=2
        else: n=n*3+1
        dem+=1
    print(dem)
