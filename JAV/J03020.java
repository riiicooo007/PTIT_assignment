import java.util.*;

public class jav{
    public static boolean check(String A){
        int len=A.length();
        for(int i=0;i<len/2+1;i++){
            if(A.charAt(i)!=A.charAt(len-i-1)) return false;
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        List<String> A=new ArrayList<>();
        while(sc.hasNextLine()) {
            String[] tmp=(sc.nextLine().trim().split("\\s+"));
            A.addAll(Arrays.asList(tmp));
        }
        int max=0;
        LinkedHashMap<String,Integer> M=new LinkedHashMap<>();
        for(int i=0;i<A.size();i++){
            String tmp=A.get(i);
            if(check(tmp)){

                if(tmp.length()>max) {

                    max=tmp.length();
                    M.clear();
                    M.put(tmp,1);
                }
                else if(tmp.length()==max){
                    M.put(tmp,M.getOrDefault(tmp,0)+1);
                }
            }
        }
        for(String key:M.keySet()){
            System.out.printf("%s %d\n",key,M.get(key));
        }

    }
}
