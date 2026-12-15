s="0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ"
t = int(input())

for _ in range(t):
    N, b = map(int, input().split())
    a = []
    while N>0:
        a.append(N%b)
        N//=b
    c=s[:b]
    for i in range(1,len(a)+1):
        print(c[a[-i]],end="")
    print()
