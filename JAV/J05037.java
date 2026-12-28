import java.util.*;

public class J05037{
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
            this.giaban=100*(int)Math.ceil(thanhtien*1.02/(100*soLuong));
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        ArrayList<MatHang> A=new ArrayList<>();
        for(int i=1;i<=t;i++){
            sc.nextLine();
            MatHang a=new MatHang(i,sc.nextLine(),sc.nextLine(),sc.nextInt(),sc.nextInt());
            A.add(a);
        }
        A.sort(
                (a,b)->Integer.compare(b.giaban,a.giaban)
        );
        for(MatHang a:A){
            System.out.printf("%s %s %s %d %d %d\n",a.ma,a.ten,a.donVi,a.phiVC,a.thanhtien,a.giaban);
        }
    }
}
