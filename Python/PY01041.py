def check(a):
    if len(a)<3: return False
    i=0
    while True:
        # print(1)
        if i+1<len(a):
            if a[i]>=a[i+1]:
                # print(i)
                break
            i += 1
        if i+1==len(a): return False
    while True:
        # print(2)
        if i+1<len(a):
            if a[i]<=a[i+1]:
                # print(i)
                return False
            i+=1
        if i+1==len(a): return True
for _ in range(int(input())):
    print("YES" if check(input()) else "NO")
