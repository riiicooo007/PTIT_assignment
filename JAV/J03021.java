import java.util.*;

public class J03021{
    static HashMap<Character,Integer> M=new HashMap<>();

    public static boolean check(String A){
        int len=A.length();
        for(int i=0;i<len/2;i++){
            if(M.get(A.charAt(i))!=M.get(A.charAt(len-i-1))) return false;
        }
        return true;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        M.put('A',1);
        M.put('B',1);
        M.put('C',1);
        M.put('D',2);
        M.put('E',2);
        M.put('F',2);
        M.put('G',3);
        M.put('H',3);
        M.put('I',3);
        M.put('J',4);
        M.put('K',4);
        M.put('L',4);
        M.put('M',5);
        M.put('N',5);
        M.put('O',5);
        M.put('P',6);
        M.put('Q',6);
        M.put('R',6);
        M.put('S',6);
        M.put('T',7);
        M.put('U',7);
        M.put('V',7);
        M.put('W',8);
        M.put('X',8);
        M.put('Y',8);
        M.put('Z',8);
        int t=sc.nextInt();
        while(t-->0){
            String A=sc.next().toUpperCase();
            System.out.println(check(A)?"YES":"NO");
        }
    }
}
