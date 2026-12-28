import java.io.*;
import java.io.FileNotFoundException;
import java.util.*;

public class J07002{
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc=new Scanner(new File("DATA.in"));
        long a= 0;
        while(sc.hasNext()){
            if(sc.hasNextInt())
                a+=(long)sc.nextInt();
            else sc.next();
        }
        System.out.print(a);
    }
}
