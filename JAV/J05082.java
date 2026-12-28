import java.util.*;

public class J05082{
    static Scanner sc=new Scanner(System.in);

    public static class KhachHang{
        String maKH,ten,gender,bDay,address;

        public void inPut(int i){
            maKH=String.format("KH%03d",i);
            ten=sc.nextLine().trim();
            gender=sc.nextLine().trim();
            bDay=sc.nextLine().trim();
            address=sc.nextLine().trim();
        }

        public void chuanHoa(){
            // tên
            String kq="";
            for(String w:ten.toLowerCase().split("\\s+")){
                kq+=Character.toUpperCase(w.charAt(0))+w.substring(1)+" ";
            }
            ten=kq.trim();
            if(bDay.charAt(2)!='/') bDay="0"+bDay;
            if(bDay.charAt(5)!='/') bDay=bDay.substring(0,3)+"0"+bDay.substring(3);
        }

        public String khoa(){
            return bDay.substring(6)+bDay.substring(3,5)+bDay.substring(0,2);
        }

        public void outPut(){
            System.out.printf("%s %s %s %s %s\n",maKH,ten,gender,address,bDay);
        }
    }

    public static void main(String[] args){
        int n=Integer.parseInt(sc.nextLine().trim());
        List<KhachHang> a=new ArrayList<>();
        for(int i=1;i<=n;i++){
            KhachHang b=new KhachHang();
            b.inPut(i);
            b.chuanHoa();
            a.add(b);
        }
        a.sort((x,y)->x.khoa().compareTo(y.khoa()));
        for(KhachHang k:a) k.outPut();
    }
}
