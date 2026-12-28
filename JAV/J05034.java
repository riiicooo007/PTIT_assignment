import java.util.*;

public class J05034{
    public static class SinhVien{
        int stt;
        String maSV;
        String hoTen;
        String lopSV;
        String email;
        String doanhNghiep;
        public SinhVien(int index,String maSV,String hoTen,String lopSV,String email,String doanhNghiep){
            this.stt=index;
            this.maSV=maSV;
            this.hoTen=hoTen;
            this.lopSV=lopSV;
            this.email=email;
            this.doanhNghiep=doanhNghiep;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        ArrayList<SinhVien> A=new ArrayList<>();
        for(int i=1;i<=t;i++){
            A.add(new SinhVien(i,sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }
        A.sort(
                (a,b)->a.hoTen.compareTo(b.hoTen)
        );
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            String s=sc.next();
            for(SinhVien sv:A){
                if(sv.doanhNghiep.equals(s)){
                    System.out.printf("%d %s %s %s %s %s\n",sv.stt,sv.maSV,sv.hoTen,sv.lopSV,sv.email,sv.doanhNghiep);
                }
            }
        }
    }
}
