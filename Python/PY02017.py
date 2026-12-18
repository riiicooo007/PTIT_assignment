for _ in range(int(input())):
    n=int(input())
    A=input().split()
    m={}
    for i in A:
        m.setdefault(i,0)
        m[i]+=1
    for key,value in m.items():
        if value%2==1:
            print(key)
            break
