import java.util.*;

public class J05036{
    public static class MatHang{
        String ma;
        String ten;
        String donVi;
        int phiVC;
        int thanhtien;
        int giaban;
        public MatHang(int index,String ten,String donVi,int donGia,int soLuong){
            this.ma=String.format("MH%02d",index);
            this.ten=ten;
            this.donVi=donVi;
            this.phiVC=(int)Math.round(donGia*soLuong*5.0/100);
            this.thanhtien=donGia*soLuong+phiVC;
            this.giaban=(int)Math.round(thanhtien*1.02);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=1;i<=t;i++){
            sc.nextLine();
            MatHang a=new MatHang(i,sc.nextLine(),sc.nextLine(),sc.nextInt(),sc.nextInt());
            System.out.printf("%s %s %s %d %d %d\n",a.ma,a.ten,a.donVi,a.phiVC,a.thanhtien,a.giaban);
        }
    }
}
