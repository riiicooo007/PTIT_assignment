def iRotate(s):
    tong=0
    for c in s:
        tong+=ord(c)-ord('A')
    return tong
def cong(c,k):
    return chr((ord(c)-ord('A')+k)%26+ord('A'))
for _ in range(int(input())):
    s=input()
    a=s[:len(s)//2]
    b=s[len(s)//2:]
    Ka = iRotate(a)
    Kb = iRotate(b)
    aa=""
    bb=""
    for _ in a:
        aa+=cong(_,Ka)
    for _ in b:
        bb+=cong(_,Kb)
    m=""
    for i in range(len(aa)):
        m+=cong(aa[i],ord(bb[i])-ord('A'))
    print(m)
