import java.io.*;
import java.util.*;

public class J07011{

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Scanner sc=new Scanner(new File("VANBAN.in"));
        //Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        LinkedHashMap<String,Integer> A=new LinkedHashMap<>();
        sc.nextLine();
        for(int i=1;i<=n;i++){
            String[] tmp=sc.nextLine().toLowerCase().split("[^a-z0-9]+");
            for(int j=0;j<tmp.length;j++){
                if(!tmp[j].isEmpty())
                    A.put(tmp[j],A.getOrDefault(tmp[j],0)+1);
            }
        }
        ArrayList<Map.Entry<String,Integer>> AA=new ArrayList<>(A.entrySet());
        AA.sort(
                (a,b)->{
                    int c= Integer.compare(b.getValue(),a.getValue());
                    if(c!=0) return c;
                    return a.getKey().compareTo(b.getKey());
                }
        );
        for(Map.Entry<String,Integer> e:AA){
            System.out.printf("%s %d\n",e.getKey(),e.getValue());
        }
    }
}
