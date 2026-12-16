for _ in range(int(input())):
    tong=1
    a=input()
    for i in a:
        if i!='0': tong*=int(i)
    print(tong)
