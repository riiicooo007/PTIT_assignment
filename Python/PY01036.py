t=int(input())
for _ in range(t):
    n=int(input())
    tong=0.000000

    for i in range((1 if n%2==1 else 2),n+1,2):
        tong+=(1/i)
    print(f"{tong:.{6}f}")
