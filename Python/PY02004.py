n=int(input())
a=input().split()
k=0
for i in range(len(a)-1):
    if a[i]!=a[i+1]: k+=1
print(k)
