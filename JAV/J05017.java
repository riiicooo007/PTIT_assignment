import java.util.ArrayList;
import java.util.Scanner;

public class J05017{
    public static class KhachHang{
        String ma;
        String ten;
        int tien;
        public KhachHang(int index,String ten,int cu,int moi){
            this.ma=String.format("KH%02d",index);
            this.ten=ten;
            int so=moi-cu;
            if(so<=50) this.tien=(int)Math.round(100*so*1.02);
            else if(so<=100) this.tien=(int)Math.round((100*50+(so-50)*150)*1.03);
            else this.tien=(int)Math.round((100*50+50*150+(so-100)*200)*1.05);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        ArrayList<KhachHang> A=new ArrayList<>();
        for(int i=1;i<=t;i++) {
            sc.nextLine();
            A.add(new KhachHang(i,sc.nextLine(),sc.nextInt(),sc.nextInt()));
        }
        A.sort(
                (a,b)->Integer.compare(b.tien,a.tien)
        );
        for(KhachHang cr:A){
            System.out.printf("%s %s %d\n",cr.ma,cr.ten,cr.tien);
        }
    }
}
