class ThiSinh:
    def __init__(self,ten,ngaySinh,diemToan,diemVan,diemAnh):
        self.ten=ten
        self.ngaySinh=ngaySinh
        self.diemToan=diemToan
        self.diemVan=diemVan
        self.diemAnh=diemAnh
    def chuanhoa(self):
        # ngaySinh
        # diem
        self.tong=self.diemToan+self.diemVan+self.diemAnh
    def inn(self):
        return f"{self.ten} {self.ngaySinh} {self.tong:.1f}"

if __name__=='__main__':
    A=ThiSinh(input(), input(), float(input()), float(input()), float(input()))
    A.chuanhoa()
    print(A.inn())
