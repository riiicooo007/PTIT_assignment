def check(s):
    for c in s:
        if c!='0' and c!='1' and c!='2': return False
    return True
for _ in range(int(input())):
    print("YES" if check(input()) else "NO")
