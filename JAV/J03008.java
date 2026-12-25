import java.util.*;
public class J03008{
    public static boolean check(String a){
        int n=a.length();
        for(int i=0;i<n;i++){
            char c=a.charAt(i);
            if(c!='2'&&c!='3'&&c!='5'&&c!='7') return false;
        }
        for(int i=0;i<n/2;i++){
            if(a.charAt(i)!=a.charAt(n-i-1)) return false;
        }
        return true;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            String a=sc.next();
            System.out.println(check(a)?"YES":"NO");
        }
    }
}
