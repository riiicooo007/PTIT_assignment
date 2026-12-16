a=[]
def sinh():
    a.append(1)
    a.append(1)
    for i in range(92):
        a.append(a[-1]+a[-2])
sinh()
for _ in range(int(input())):
    A,b=map(int,input().split())
    for i in range(A,b+1):
        print(a[i-1],end=" ")
    print()
