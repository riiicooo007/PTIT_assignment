class KhachHang:
    def __init__(self,i,ten,cu,moi):
        self.maKh="KH"+str(i+1).zfill(2)
        self.ten=ten
        self.so=moi-cu
        so=self.so
        if so<=50:
            # self.donGia=100
            self.tien=so*100*(1+2/100)
        elif so<=100:
            # self.donGia=150
            # self.pPhi=3/100
            self.tien=(50*100+(so-50)*150)*(1+3/100)
        else:
            # self.donGia=200
            # self.pPhi=5/100
            self.tien=(50*100+50*150+(so-100)*200)*(1+5/100)
        # self.tien=so*self.donGia*(1+self.pPhi)

def main():
    A=[]
    for i in range(int(input())):
        A.append(KhachHang(i,input(),int(input()),int(input())))
    B=sorted(A,key=lambda x:x.tien,reverse=True)
    for i in range(len(B)):
        print(B[i].maKh,B[i].ten,round(B[i].tien))

if __name__=='__main__':
    main()
