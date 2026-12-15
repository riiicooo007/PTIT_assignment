t=int(input())
for _ in range(t):
    n=int(input())
    a=[]
    i=2
    while i<=n**0.5+1:
        if n%i==0:
            count=0
            while(n%i==0):
                count+=1
                n//=i
            a.append([i,count])
        i+=1
    if n>1: a.append([n,1])
    print("1",end=" ")
    for k in range(len(a)):
        print(f" * {a[k][0]}^{a[k][1]}",end=" ")
    print()
