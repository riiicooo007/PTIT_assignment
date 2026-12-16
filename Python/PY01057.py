def check(a):
    if a=='2' or a=='3' or a=='5' or a=='7': return True
    # print("lỗi ni")
    return False

def isprime(a):
    for i in range(2,int(a**0.5)+1):
        if a%i==0:
            # print("lỗi i")
            return False
    # print(4444,a,end=" ")
    return a>=2
def xuly(n):
    for i in range(len(n)):
        # print("i=",i,"n[i]=",n[i])
        if (isprime(i)==True and check(n[i])==False)or(isprime(i)==False and check(n[i])==True):
            # print(1,end=" ")
            return False
    return True

for _ in range(int(input())):
    print("YES" if xuly(input()) else "NO")
