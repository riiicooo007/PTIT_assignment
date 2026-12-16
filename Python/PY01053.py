for _ in range(int(input())):
    tong=0
    a=input()
    for i in a:
        tong+=int(i)
    print("YES" if tong%3==0 else "NO")
