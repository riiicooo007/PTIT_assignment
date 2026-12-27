import java.util.*;

public class J03023{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            HashMap<Character,Integer> A=new HashMap<>();
            A.put('I',1);
            A.put('V',5);
            A.put('X',10);
            A.put('L',50);
            A.put('C',100);
            A.put('D',500);
            A.put('M',1000);
            String s=sc.next();
            int a=0;
            int len=s.length();
            for(int i=0;i<len-1;i++){
                if(A.get(s.charAt(i))<A.get(s.charAt(i+1))) a-=A.get(s.charAt(i));
                else a+=A.get(s.charAt(i));
            }
            a+=A.get(s.charAt(len-1));
            System.out.println(a);
        }
    }
}
