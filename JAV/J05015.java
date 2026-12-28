import java.util.*;

public class J05015{
    public static class CuaRo{
        String ma="";
        String hoTen;
        String donVi;
        int vantoc;
        int phut;
        public CuaRo(String ten,String dv,String veDich){
            this.hoTen=ten;
            this.donVi=dv;
            int giove=Integer.parseInt(veDich.substring(0,1));
            giove=giove>=6?giove:giove+12;
            this.phut=(giove*60+Integer.parseInt(veDich.substring(2))-6*60);
            this.vantoc=(int)Math.round(120*60.0/phut);
            String[] a=(donVi+" "+hoTen).split("\\s+");
            for(String s:a){
                ma+=s.charAt(0);
            }
            ma=ma.toUpperCase();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        ArrayList<CuaRo> A=new ArrayList<>();
        for(int i=1;i<=t;i++) {
            A.add(new CuaRo(sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }
        A.sort(
                (a,b)->Integer.compare(a.phut,b.phut)
        );
        for(CuaRo cr:A){
            System.out.printf("%s %s %s %d Km/h\n",cr.ma,cr.hoTen,cr.donVi,cr.vantoc);
        }
    }
}
