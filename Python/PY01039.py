def check(a):
    for i in range(0, len(a), 2):
        if a[i] != a[0] or (i+1<len(a) and a[i + 1]!= a[1]) :
            print("NO")
            return
    print("YES")
for _ in range(int(input())):
    check(input())
