s=input()
dem=0
for c in s:
    if c=='4' or c=='7':
        dem+=1
print("YES" if dem==7 or dem==4 else "NO")
