def isprime(a):
    for i in range(2,int(a**0.5)):
        if a%i==0: return False
    return a>=2
def check(a):
    tong=0
    for i in range(0,len(a),2):
        x=int(a[i])
        if x%2==1: return False
        tong+=x
        if i+1<len(a):
            y=int(a[i+1])
            if y%2==0: return False
            tong+=y
    return isprime(tong)

for _ in range(int(input())):
    print("YES" if check(input()) else "NO")
