import java.util.*;

public class J05014{
    public static class ThiSinh{
        String ma;
        String ten;
        String mon;
        double diem;
        String trangthai;
        public ThiSinh(int index,String ten,String mon1,double tin,double chuyen){
            this.ma=String.format("GV%02d",index);
            this.ten=ten;
            char c1=mon1.charAt(0);
            char c2=mon1.charAt(1);
            this.mon=c1=='A'?"TOAN":c1=='B'?"LY":"HOA";
            double uutien=c2=='1'?2.0:c2=='2'?1.5:c2=='3'?1.0:0.0;
            this.diem=tin*2+uutien+chuyen;
            this.trangthai=diem>=18?"TRUNG TUYEN":"LOAI";
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        ArrayList<ThiSinh> A=new ArrayList<>();
        for(int i=1;i<=t;i++){
            sc.nextLine();
            A.add(new ThiSinh(i,sc.nextLine(),sc.nextLine(),sc.nextDouble(),sc.nextDouble()));
        }
        A.sort(
                (a,b)->Double.compare(b.diem,a.diem)
        );
        for(ThiSinh hs:A){
            System.out.printf("%s %s %s %.1f %s\n",hs.ma,hs.ten,hs.mon,hs.diem,hs.trangthai);
        }
    }
}
