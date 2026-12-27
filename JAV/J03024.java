import java.util.*;

import static java.lang.Character.isDigit;

public class J03024{
    public static int check(String s){
        int len=s.length();

        int chan=0;
        int le=0;
        for(int i=0;i<len;i++){
            char c=s.charAt(i);
            if(!isDigit(c)) return 0;
            else {
                if((c-'0')%2==0) chan++;
                else if((c-'0')%2==1) le++;
            }
        }
        if(len%2==1) return 2;
        if(chan>le) return 1;
        return 2;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            String s=sc.next();
            int a=check(s);
            System.out.println(a==0?"INVALID":a==1?"YES":"NO");
        }
    }
}
