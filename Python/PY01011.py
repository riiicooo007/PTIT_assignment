def sinh(s,len):
    global n
    if s[:1]=="0": return
    if s.__len__()==len/2 :
        ss=s+s[::-1]
        if ss<n or ss.__len__()<n.__len__():
            print(ss,end=" ")
        return
    for i in range(0,9,2):
        sinh(s+str(i),len)

t=int(input())
for _ in range(t):
    n=input()
    l=n.__len__()
    s=""
    for i in range(2,l+1,2):
        sinh(s,i)
    print()
