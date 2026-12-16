dem=[0]*3
tt=[[],[],[],[]]
def check_and_set(a,k):
    for i in range(len(a)):
        if a[i]=='?': dem[k]+=i+1
def sinh(a,n,j):
    if n==0:
        tt[j].append(a)
    elif n==1:
        for i in range(1,10):
            sinh(str(i)+a[1],0,j)
    elif n==2:
        for i in range(10):
            sinh(a[0]+str(i),0,j)
    elif n==3:
        for i in  range(1,10):
            sinh(str(i)+a[1],2,j)
# dem=1 -> dấu hỏi ở vị trí 1
# dem=2 -> dấu hỏi ở vị trí 2
# dem=3 -> dấu hỏi ở cả 2 vị trí
def check(dau):
    if dau=='?':
        tt[3].append("+")
        tt[3].append("-")
        tt[3].append("*")
        tt[3].append("/")
    else: tt[3].append(dau)
def tong(a,b,dau):
    if dau=='+': return a+b
    elif dau=='-': return a-b
    elif dau=='*': return a*b
    elif dau=="/":
        if b==0: return -1
        else: return a/b

def xuly():
    for TH1 in tt[0]:
        for TH2 in tt[1]:
            for KQ in tt[2]:
                for d in tt[3]:
                    # print(f"{TH1}{d}{TH2}={KQ}")
                    if tong(int(TH1), int(TH2), d) == int(KQ):
                        print(f"{TH1} {d} {TH2} = {KQ}")
                        return True
    return False
for _ in range(int(input())):
    dem = [0] * 3
    tt = [[], [], [], []]
    tHang1, dau, tHang2, bang, ketqua = map(str, input().split())
    check_and_set(tHang1, 0)
    check_and_set(tHang2, 1)
    check_and_set(ketqua, 2)
    check(dau)
    sinh(tHang1, dem[0], 0)
    sinh(tHang2, dem[1], 1)
    sinh(ketqua, dem[2], 2)
    if xuly()==False: print("WRONG PROBLEM!")
