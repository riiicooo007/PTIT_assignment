def isprime(n):
    for i in range(2,int(n**0.5)+1):
        if n%i==0: return False
    return n>=2

for _ in range(int(input())):
    tong=0
    a=input()
    for i in a:
        tong+=int(i)
    print("YES" if isprime(tong) else "NO")
