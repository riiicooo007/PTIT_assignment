from math import gcd

def to_int(s):
    tong=0
    for c in s:
        tong=tong*10+ord(c)-ord('0')
    return tong

t=int(input())
for _ in range(t):
    a=input()
    print("YES" if gcd(to_int(a),to_int(a[::-1]))==1 else "NO")
