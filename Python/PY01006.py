def check(n):
    for c in n:
        if c!='4' and c!='7': return False
    return True

t=int(input())
for _ in range(t):
    n=input()
    print("YES" if check(n) else "NO")
