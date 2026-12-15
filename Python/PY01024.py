def check(n):
    c=ord(n[0])
    tong=c-ord('0')
    for i in range(1,len(n)):
        tong+=ord(n[i])-ord('0')
        if abs(ord(n[1])-c)!=2: return False
    return tong%10==0

t=int(input())
for _ in range(t):
    print("YES" if check(input()) else "NO")
