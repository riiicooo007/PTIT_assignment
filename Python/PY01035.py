def toint(c):
    # print(c)
    return ord(c)-ord('0')
n=input()
if len(n)%3==1:
    n="00"+n
elif len(n)%3==2:
    n="0"+n

a=""
for i in range (0,len(n),3):
    a+=str(toint(n[i])*4+toint(n[i+1])*2+toint(n[i+2])*1)
print(a)
