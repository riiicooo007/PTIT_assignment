def check():
    s = input()
    n = (len(s) // 2)+1
    for i in range(n):
        a=abs(ord(s[i])-ord(s[i+1]))
        b=abs(ord(s[len(s)-i-1])-ord(s[len(s)-i-2]))
        # print(a,b)
        if a!=b:
            return False
    return True

t = int(input())
for _ in range(t):
    print("YES" if check() else "NO")

