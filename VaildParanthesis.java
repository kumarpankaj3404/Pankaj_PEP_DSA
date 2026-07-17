import java.util.*;
public class VaildParanthesis {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        Deque<Character> st = new ArrayDeque<>();

        String str = sc.nextLine();
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == '(' || str.charAt(i) == '{' || str.charAt(i) == '['){
                st.push(str.charAt(i));
            }
            else
            {
                if(str.charAt(i) == ')' && st.peek() != '('){
                    System.out.println(false);
                    return;
                }
                if(str.charAt(i) == ']' && st.peek() != '['){
                    System.out.println(false);
                    return;
                }
                if(str.charAt(i) == '}' && st.peek() != '{'){
                    System.out.println(false);
                    return;
                }
                st.poll();
            }
        }
        if(!st.isEmpty()){
            System.out.println(false);
            return;
        }
        System.out.println(true);
    }
}
