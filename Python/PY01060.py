for _ in range(int(input())):
    tong=0
    tich=1
    a=input()
    for i in range(len(a)):
        if i%2==1: tong+=int(a[i])
        else:
            if a[i]!='0': tich*=int(a[i])
    print(tich,tong)
