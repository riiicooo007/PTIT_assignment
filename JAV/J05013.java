import java.util.*;

public class J05013{
    public static class HoSo{
        String ma;
        String ten;
        double tong;
        String trangthai;

        public HoSo(int index,String ten,double lt,double th){
            this.ma=String.format("TS%02d",index);
            this.ten=ten;
            this.tong=((lt>10?lt/10:lt)+(th>10?th/10:th))/2;
            trangthai=tong<5?"TRUOT":tong<8?"CAN NHAC":tong<=9.5?"DAT":"XUAT SAC";
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        ArrayList<HoSo> A=new ArrayList<>();
        for(int i=1;i<=t;i++){
            sc.nextLine();
            A.add(new HoSo(i,sc.nextLine(),sc.nextDouble(),sc.nextDouble()));
        }
        A.sort(
                (a,b)->Double.compare(b.tong,a.tong)
        );
        for(HoSo hs:A){
            System.out.printf("%s %s %.2f %s\n",hs.ma,hs.ten,hs.tong,hs.trangthai);
        }
    }
}
