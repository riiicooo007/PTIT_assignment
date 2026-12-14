n=input()
count=0
while True:
    tong=0
    count+=1

    for c in n:
        tong+=(ord(c)-ord('0'))
    # print(n, count,tong)
    n=str(tong)
    if len(n)==1:
        print(count)
        break
