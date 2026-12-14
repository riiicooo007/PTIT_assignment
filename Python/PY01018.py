P = "ABCDEFGHIJKLMNOPQRSTUVWXYZ_."
while True:
    t=input()
    if(t=="0"): break
    s=""
    a,b=map(str,t.split())
    k=int(a)
    for c in b:
        s+=P[(P.index(c)+k)%28]
    print(s[::-1])
