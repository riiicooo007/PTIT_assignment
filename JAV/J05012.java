import java.util.*;

public class J05012{
    public static class HoaDon{
        String maHD;
        String tenMH;
        int soLuong;
        long donGia;
        long chietKhau;
        long tien;
        public HoaDon(String ma,String ten,int sLuong,long gia,long cKhau){
            this.maHD=ma;
            this.tenMH=ten;
            this.soLuong=sLuong;
            this.donGia=gia;
            this.chietKhau=cKhau;
            this.tien=donGia*soLuong-chietKhau;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();

        ArrayList<HoaDon> A=new ArrayList<>();
        while(t-->0){
            sc.nextLine();
            A.add(new HoaDon(sc.nextLine(),sc.nextLine(),sc.nextInt(),sc.nextLong(),sc.nextLong()));
        }
        A.sort(
                (a,b)->Long.compare(b.tien,a.tien)
        );
        for(int i=0;i<A.size();i++){
            HoaDon tmp=A.get(i);
            System.out.printf("%s %s %d %d %d %d\n",tmp.maHD,tmp.tenMH,tmp.soLuong,tmp.donGia,tmp.chietKhau,tmp.tien);
        }
    }
}
