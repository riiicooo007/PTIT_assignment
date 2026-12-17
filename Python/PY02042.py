def bigInteger(param):
    tong=0
    for c in param:
        tong=tong*10+int(c)
    return tong
print(bigInteger(input())-bigInteger(input()))
