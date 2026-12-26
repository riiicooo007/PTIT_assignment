import java.math.BigInteger;
import java.util.*;
public class J03013{

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            BigInteger A= new BigInteger(sc.next());
            BigInteger B= new BigInteger(sc.next());
            int len=Math.max(A.toString().length(),B.toString().length());
            System.out.println(String.format("%0"+len+ "d",B.subtract(A).abs()));
        }
    }
}
