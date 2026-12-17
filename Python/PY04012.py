class SinhVien:
    def __init__(self,maSV,tenSV,lopSV):
        self.maSV=maSV
        self.tenSV=tenSV
        self.lopSV=lopSV
    def diem(self,diemdanh):
        dm=10
        for status in diemdanh:
            if status=='v': dm-=2
            elif status=='m': dm-=1
            elif status=='x': continue
        self.diemSV= dm if dm>0 else 0

def main():
    SV={}
    t=int(input())
    for _ in range(t):
        A=SinhVien(input(),input(),input())
        SV.setdefault(A.maSV,A)
    for _ in range(t):
        ma,diemdanh=input().split()
        SV[ma].diem(diemdanh)
    for svien in SV.values():
        print(f"{svien.maSV} {svien.tenSV} {svien.lopSV} {svien.diemSV}{" KDDK" if svien.diemSV<=0 else ""}")

if __name__=='__main__':
    main()
