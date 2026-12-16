def isprime(a):
    for i in range(2,int(a**0.5+1)):
        if a%i==0: return False
    return a>=2
for _ in range(int(input())):
    print("YES" if isprime(int(input()[-4:])) else "NO")
