def check(n):
    for i in range(2,int(n**0.5)+1):
        if n%i==0: return False
    return n>=2

for _ in range(int(input())):
    s=input()
    dem=0
    if check(len(s))==False:
        print("NO")
        continue
    for c in s:
        if c=='2' or c=='3' or c=='5' or c=='7': dem+=1
    print("YES" if dem>len(s)-dem else "NO")
