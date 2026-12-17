# bài này nộp gần chạm time limit. hên xui 

ds=[]
def binary_search(a):
    l=0
    r=len(ds)
    m=(l+r)//2
    while l<m and m<r:
        if ds[m]>a:
            r=m
            m = (l + r) // 2
        elif ds[m]<a:
            l=m
            m = (l + r) // 2
        else: return m
    return m
def sinh():
    M=10**18
    for i in range(60):
        n=2**i
        if n<=M:
            for j in range(38):
                m=n*(3**j)
                if m<=M:
                    for k in range(26):
                        p=m*(5**k)
                        if p<=M: ds.append(p)
    ds.sort()
sinh()
for _ in range(int(input())):
    a=int(input())

    j=binary_search(a)
    print(j+1 if ds[j]==a else "Not in sequence")
