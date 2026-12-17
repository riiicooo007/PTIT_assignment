class LuongMua:
    def __init__(self,diaDiem,index):
        self.tenTram=diaDiem
        self.id="T"+str(index).zfill(2)
        self.tongThoiGian=0
        self.tongLuongMua=0

    def add(self,batdau,ketthuc,luongmua):
        self.tongThoiGian+=(int(ketthuc[:2])-int(batdau[:2]))*60+int(ketthuc[-2:])-int(batdau[-2:])
        self.tongLuongMua+=luongmua
    def inn(self):
        return f"{self.id} {self.tenTram} {self.tongLuongMua*60/self.tongThoiGian:.2f}"
def main():
    tram={}
    i=0
    for _ in range(int(input())):
        dd=input()
        if dd not in tram:
            i+=1
            tram[dd]=LuongMua(dd,i)

        tram[dd].add(input(),input(),int(input()))
    for tramDo in tram.keys():
        print(tram[tramDo].inn())

if __name__=='__main__':
    main()
