import java.util.*;

import static java.lang.Character.isDigit;

public class J03025{
    public static boolean check(String s){
        int dem=0;
        int len=s.length();
        for ( int i=0;i<len/2;i++){
            if(s.charAt(i)!=s.charAt(len-i-1)) dem++;
        }
        if((dem==1&&len%2==0)||(dem<=1&&len%2==1)) return true;
        return false;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            System.out.println(check(sc.next())?"YES":"NO");
        }
    }
}
