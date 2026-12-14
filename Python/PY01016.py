t=int(input())
for _ in range(t):
    str = ""
    char = ""
    s=input()
    for c in s:
        if c.isdigit():
            str=str+char*int(c)
        else: char=c
    print(str)
