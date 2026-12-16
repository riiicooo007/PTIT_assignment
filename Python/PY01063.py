for _ in range(int(input())):
    s=input()
    n=input()
    dem=0
    i=0
    while i<=len(s)-len(n):
        if s[i:i+len(n)]==n:
            i+=len(n)
            dem+=1
        else: i+=1
    print(dem)
