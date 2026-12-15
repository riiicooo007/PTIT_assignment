def check(s):
    count=0
    i=1
    while i<=len(s):
        if s[-i]!='6' and s[-i]!='8':
            return False
        elif s[-i]=='8':
            count+=1
        elif s[-i]=='6':
            count=0
        if count==3:
            return False
        i+=1
    return True

print("YES" if check(input()) else "NO")
