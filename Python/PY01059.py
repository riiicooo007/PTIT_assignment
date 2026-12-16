def isprime(a):
    for i in range(2,int(a**0.5)+1):
        if a%i==0: return False
    return a>=2
def xuly(n):
    return isprime(int(n[-4:]))

for _ in range(int(input())):
    tong=0
    tich=1
    a=input()
    for i in range(len(a)):
        if i%2==0: tong+=int(a[i])
        else:
            if a[i]!='0': tich*=int(a[i])
    print(tong,tich if tich!=1 else 0)
