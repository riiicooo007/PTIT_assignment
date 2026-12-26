import java.math.BigInteger;
import java.util.*;
public class J03016{

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0) {
            BigInteger A = new BigInteger(sc.next());
            System.out.println(A.mod(new BigInteger("11")).equals(new BigInteger("0"))?1:0);
        }
    }
}
