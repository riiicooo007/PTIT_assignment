import java.util.*;

public class J03022{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StringBuilder s=new StringBuilder();
        while(sc.hasNextLine()){
            s.append(sc.nextLine()).append(" ");
        }
        String[] S=s.toString().split("[.?!]");
        for(int i=0;i<S.length;i++){
            String x=S[i].trim().replaceAll("\\s+"," ").toLowerCase();
            if(!x.isEmpty()){
                System.out.println(Character.toString(x.charAt(0)).toUpperCase()+x.substring(1));
            }

        }
    }
}
