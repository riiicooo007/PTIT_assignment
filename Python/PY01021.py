t=int(input())
for _ in range(t):
    a=sorted(input())
    tong = 0
    for i in range(len(a)):
        if a[i].isdigit():
            tong += int(a[i])
        else:
            s=""
            for c in a[i:]:
                s+=c
            print(s+str(tong))
            break
