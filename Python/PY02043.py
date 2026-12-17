for _ in range(int(input())):
    n=input()
    m=input()
    dem=0
    i=0
    while i<len(n)-len(m)+1:
        if m==n[i:len(m)+i]:
            i+=len(m)
            dem+=1
        else: i+=1
    print(dem)
