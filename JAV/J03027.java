import java.util.*;
import static java.lang.Math.max;

public class J03027{
    public static StringBuilder xuly(String s){
        Stack<Character> A=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(!A.empty()&&s.charAt(i)==A.peek()){
                A.pop();
            }
            else A.push(s.charAt(i));
        }
        StringBuilder S=new StringBuilder();
        while(!A.empty()){
            S.append(A.peek());
            A.pop();
        }
        S.reverse();
        return S;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StringBuilder s=xuly(sc.next());
        System.out.println(s.length()==0?"Empty String":s);

    }
}
