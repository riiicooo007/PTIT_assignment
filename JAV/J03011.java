import java.math.BigInteger;
import java.util.*;
public class J03011{

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            BigInteger A= new BigInteger(sc.next());
            BigInteger B= new BigInteger(sc.next());
            System.out.println(B.gcd(A));
        }
    }
}
