package Stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;


public class Stack1 {
    static void reverse(String s){
        Deque<Character> st = new ArrayDeque<>();
        String rs = "";
        for(char x : s.toCharArray()){
            st.push(x);
        }
        for(char x : st){
            rs += x;
        }
        System.out.println(rs);
    }
    static boolean checkNgoac(String s){
        Deque<Character> st = new ArrayDeque<>();
        for(char x : s.toCharArray()){
            if(x == '(' || x== '{' || x == '['){
                st.push(x);
            }
            else {
                if(st.isEmpty()) return false;
                char top = st.pop();
                if(x == ')' && top != '(') return false;
                if(x == '}' && top != '{') return  false;
                if(x == ']' && top != '[') return false;

            }
        }
        return st.isEmpty();
    }
    // Tính biểu thức hậu tố
    static int calculate(char[] s){
        Deque<Integer> st = new ArrayDeque<>();
        for(char x : s){
            if(x == '+' || x == '-' ||x == '*' ||x == '/' ){
                int b = st.pop();
                int c = st.pop();
                int result = 0;
                switch (x){
                    case '+':
                        result = b + c;
                        break;
                    case '-':
                        result = c - b;
                        break;
                    case '*':
                        result = b * c;
                        break;
                    case '/':
                        result = c / b;
                        break;
                }
                st.push(result);
            }else{
                st.push( x - '0');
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
