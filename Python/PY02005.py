n=int(input())
a=[*map(int,input().split())]
k=0
for i in range(1,n):
    for j in range(i+1,n+1):
        if a[-i]<a[-j]: k+=1
print(k)
