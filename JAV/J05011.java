import java.util.*;

public class J05011{
    public static class GameThu{
        String ma;
        String ten;
        int phut;
        public GameThu(String ma,String ten,String vao,String ra){
            this.ma=ma;
            this.ten=ten;
            this.phut=Integer.parseInt(ra.substring(0,2))*60+Integer.parseInt(ra.substring(3,5))-Integer.parseInt(vao.substring(0,2))*60-Integer.parseInt(vao.substring(3,5));

        }
        public void add(String vao,String ra){
            this.phut+=Integer.parseInt(ra.substring(0,2))*60+Integer.parseInt(ra.substring(3,5))-Integer.parseInt(vao.substring(0,2))*60-Integer.parseInt(vao.substring(3,5));

        }
    }
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        ArrayList<GameThu> A=new ArrayList<>();
        for(int i=1;i<=t;i++){
            String ma=sc.nextLine();
            String ten=sc.nextLine();
            String vao=sc.nextLine();
            String ra=sc.nextLine();
            A.add(new GameThu(ma,ten,vao,ra));
        }
        A.sort((a,b)->Integer.compare(b.phut,a.phut));
        for(GameThu gt:A){
            System.out.printf("%s %s %d gio %d phut\n",gt.ma,gt.ten,gt.phut/60,gt.phut%60);
        }
    }
}
