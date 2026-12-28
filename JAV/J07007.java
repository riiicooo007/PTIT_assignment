import java.io.*;
import java.util.*;

public class J07007{
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Scanner sc=new Scanner(new File("VANBAN.in"));
        //Scanner sc=new Scanner(System.in);
        TreeSet<String> a=new TreeSet<>();
        while(sc.hasNext()){
            a.add(sc.next().toLowerCase());
        }
        for(String s:a){
            System.out.println(s);
        }
    }
}
