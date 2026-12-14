def check(n):
    c=n[:1:]
    for i in n:
        if c>i: return False
        c=i
    return True

t=int(input())
for _ in range(t):
    n=input()
    print("YES" if check(n) else "NO")
