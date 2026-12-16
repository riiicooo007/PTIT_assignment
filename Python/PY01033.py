from math import gcd
b=[]
L,R=map(int,input().split())
def check():
    if gcd(b[0],b[1])==1 and gcd(b[0],b[2])==1 and gcd(b[1],b[2])==1:
        return True
    return False
def sinh(value,index):
    # print(index,b)
    if index==3:
        if check():
            print(f"({b[0]}, {b[1]}, {b[2]})")
        return
    for i in range(value+1,R+1):
        b.append(i)
        sinh(i,index+1)
        b.pop()
for i in range(L,R-1):
    b.append(i)
    sinh(i,1)
    b.pop()




