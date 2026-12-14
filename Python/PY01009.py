def check(s):
    hoa=0
    thuong=0
    for c in s:
        if c.isupper(): hoa+=1
        else: thuong+=1
    return hoa>thuong

s=input()
print(s.upper() if check(s) else s.lower())
