def isprime(s):
    for i in range(2,int(s**0.5+1)):
        if s%i==0: return False
    return True
for _ in range(int(input())):
    dem=0
    s=input()
    for c in s:
        if c=='2' or c=='3' or c=='5' or c=='7':
           dem+=1
    print("YES" if dem>len(s)-dem and isprime(len(s)) else "NO")
          
