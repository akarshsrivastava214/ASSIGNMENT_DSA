import java.util.*;
public class ReverseStringUsingStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char[] stack = new char[str.length()];
        int top = -1;
        for (int i = 0; i < str.length(); i++) {
            stack[++top] = str.charAt(i);
        }
        String rev = "";
        while (top != -1) {
            rev += stack[top--];
        }
        System.out.println(rev);
    }
}
