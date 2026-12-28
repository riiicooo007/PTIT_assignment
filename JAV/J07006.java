import java.io.*;
import java.util.ArrayList;

public class J07006{
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream sc=new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<Integer> a=(ArrayList<Integer>)sc.readObject();
        int[] k=new int[1000];
        for(int i=0;i<a.size();i++){
            k[a.get(i)]++;
        }
        for(int i=0;i<1000;i++){
            if(k[i]>0){
                System.out.printf("%d %d\n",i,k[i]);
            }
        }
    }
}
