import java.util.*;

public class J05010{
    public static class MatHang{
        int ma;
        String ten;
        String theLoai;
        double loiNhuan;
        public MatHang(int ma,String ten,String theLoai,double giaMua,double giaBan){
            this.ma=ma;
            this.ten=ten;
            this.theLoai=theLoai;
            this.loiNhuan=giaBan-giaMua;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        ArrayList<MatHang> A=new ArrayList<>();
        int dem=1;
        while(t-->0){
            sc.nextLine();
            A.add(new MatHang(dem,sc.nextLine(),sc.nextLine(),sc.nextDouble(),sc.nextDouble()));
            dem++;
        }
        A.sort(
                (a,b)->Double.compare(b.loiNhuan,a.loiNhuan)
        );
        for(MatHang tmp:A){
            System.out.printf("%d %s %s %.2f\n",tmp.ma,tmp.ten,tmp.theLoai,tmp.loiNhuan);
        }
    }
}
