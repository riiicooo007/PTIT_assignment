import java.io.*;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.*;

public class J07003{
    public static void xuly(String s){
        if(s.length()==1){
            return;
        }
        else{
            int len=s.length()/2;
            BigInteger a1=new BigInteger(s.substring(0,len));
            BigInteger a2=new BigInteger(s.substring(len));
            String ss=(a1.add(a2)).toString();
            System.out.println(ss);
            xuly(ss);
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc=new Scanner(new File("DATA.in"));
        String s=sc.next();
        xuly(s);
    }
}
