def check(n):
    for i in range(2,int(n**0.5)+1):
        if n%i==0: return False
    return n>=2
for _ in range(int(input())):
    a=input()
    print("YES" if check(int(a[:3])) and check(int(a[-3:])) else "NO")
