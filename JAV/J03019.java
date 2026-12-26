import java.util.Scanner;

public class J03019{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        StringBuilder a=new StringBuilder();
        char max='a';
        for (int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)>=max){
                max=s.charAt(i);
                a.append(s.charAt(i));
            }
        }
        a.reverse();
        System.out.println(a);
    }
}
