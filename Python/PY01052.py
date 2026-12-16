for _ in range(int(input())):
    tong=0
    a=input()
    for i in a:
        tong+=int(i)
    # print(tong,str(tong)[::-1])
    tong=str(tong)
    print("YES" if tong==tong[::-1] and len(tong)>1 else "NO")
