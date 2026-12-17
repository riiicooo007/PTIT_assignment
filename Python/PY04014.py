class HocSinh:
    def __init__(self,id,ten,toan,van,nngu,ly,hoa,sinh,su,dia,gdcd,cnghe):
        self.id="HS"+str(id).zfill(2)
        self.ten=ten
        self.toan=toan
        self.van=van
        self.nngu=nngu
        self.ly=ly
        self.hoa=hoa
        self.sinh=sinh
        self.su=su
        self.dia=dia
        self.gdcd=gdcd
        self.cnghe=cnghe
        tong=toan*2+van*2+nngu+ly+hoa+sinh+su+dia+gdcd+cnghe
        self.diemTb=round(tong/12+1e-9,1)
        tb=self.diemTb
        self.hang="XUAT SAC" if tb>=9 else "GIOI" if tb>=8 else "KHA" if tb>=7 else "TB" if tb>=5 else "YEU"

def main():
    HS={}
    for _ in range(int(input())):
        A=HocSinh(_+1,input(),*map(float,input().split()))
        HS.setdefault(A.id,[])
        HS[A.id]=[A.id,A.ten,A.diemTb,A.hang]
    for _ in sorted(HS.values(),key=lambda x:x[2],reverse=True):
        print(*_)

if __name__=='__main__':
    main()
