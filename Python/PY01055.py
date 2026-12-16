def check(a):
    if len(a)%2==0:
        # print(1)
        return False
    if a[0]==a[1]:
        # print(2)
        return False
    c=a[0]
    for i in range(2,len(a),2):
        if a[i]!=c:
            # print(3)
            return False
    return True
for _ in range(int(input())):
    print("YES" if check(input()) else "NO")
