import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static java.time.temporal.ChronoUnit.DAYS;

public class J05016{
    public static class KhachHang{
        String ma;
        String ten;
        String soPhong;
        int soNgay;
        int tongtien;
        public KhachHang(int index,String ten,String soPhong,String nhan,String tra,int them){
            this.ma=String.format("KH%02d",index);
            this.ten=ten;
            this.soPhong=soPhong;
            DateTimeFormatter f= DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate vao=LocalDate.parse(nhan.trim(),f);
            LocalDate ra=LocalDate.parse(tra.trim(),f);
            this.soNgay=(int)DAYS.between(vao,ra)+1;
            char tang=soPhong.charAt(0);
            int gia=tang=='1'?25:tang=='2'?34:tang=='3'?50:80;
            this.tongtien=soNgay*gia+them;

        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        ArrayList<KhachHang> A=new ArrayList<>();
        for(int i=1;i<=t;i++) {
            sc.nextLine();
            A.add(new KhachHang(i,sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextInt()));
        }
        A.sort(
                (a,b)->Integer.compare(b.tongtien,a.tongtien)
        );
        for(KhachHang cr:A){
            System.out.printf("%s %s %s %d %d\n",cr.ma,cr.ten,cr.soPhong,cr.soNgay,cr.tongtien);
        }
    }
}
