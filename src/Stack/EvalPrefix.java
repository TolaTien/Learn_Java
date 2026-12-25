package Stack;

import java.util.*;

public class EvalPrefix {
    static int calculate(char[] s){
        Deque<Integer> st = new ArrayDeque<>();
        for(int i = s.length -1; i>=0; i--){
            if(s[i] == '+' || s[i] == '-' || s[i] == '/' || s[i] == '*'){
                int a = st.pop();
                int b = st.pop();
                int result = 0;
                switch (s[i]){
                    case '+':
                        result = a+ b;
                        break;
                    case '-':
                        result = a- b;
                        break;
                    case '*':
                        result = a* b;
                        break;
                    case '/':
                        result = a/ b;
                        break;
                }
                st.push(result);
            }else{
                st.push(s[i] - '0');
            }
        }
        return st.pop();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            char[] s = sc.next().toCharArray();
            System.out.println(calculate(s));
        }
    }
}
