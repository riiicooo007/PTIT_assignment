import java.util.*;

public class J05009{
    public static class ThiSinh{
        String name;
        String birth;
        double tong;
        public ThiSinh(String name,String birth,double toan,double van,double anh){
            this.name=name;
            this.birth=birth;
            this.tong=toan+van+anh;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        LinkedHashMap<Integer,ThiSinh> A=new LinkedHashMap<>();
        Integer dem=1;
//        sc.nextLine();
        double max=0;
        while(t-->0){
            sc.nextLine();
            ThiSinh ts=new ThiSinh(sc.nextLine(),sc.nextLine(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble());
            if(ts.tong>max){
                A.clear();
                A.put(dem,ts);
                max=ts.tong;
            }
            else if(ts.tong==max)
                A.put(dem,ts);
            dem++;
        }
        for(Integer key:A.keySet()){
            System.out.printf("%d %s %s %.1f\n",key,A.get(key).name,A.get(key).birth,A.get(key).tong);
        }
    }
}
