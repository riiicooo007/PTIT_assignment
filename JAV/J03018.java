import java.math.BigInteger;
import java.util.*;

import static java.lang.Math.pow;

public class J03018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0) {
            BigInteger A = new BigInteger(sc.next());
            BigInteger k = A.mod(BigInteger.valueOf(4));
            int n = k.intValue();
            int a=(int)(1+pow(2,n)+pow(3,n)+pow(4,n));
            System.out.println(a%5);
        }
    }
}
