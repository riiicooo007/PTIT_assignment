import java.util.*;
public class J03010{

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        HashMap<String,Integer> M=new HashMap<>();
        while(t-->0){
            String[] S=sc.nextLine().trim().split("\\s+");
            int len=S.length;
            String mail=S[len-1].toLowerCase();
            for(int i=0;i<len-1;i++){
                mail+=S[i].substring(0,1).toLowerCase();
            }
            if(M.containsKey(mail)) {
                M.put(mail, M.get(mail) + 1);
                mail += M.get(mail);
            }
            else{
                M.put(mail,1);
            }

            mail+="@ptit.edu.vn";
            System.out.println(mail);
        }
    }
}
