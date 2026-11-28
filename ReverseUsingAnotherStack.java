import java.util.*;
public class ReverseUsingAnotherStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] stack1 = new int[n];
        int[] stack2 = new int[n];
        for (int i = 0; i < n; i++) {
            stack1[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            stack2[i] = stack1[n - 1 - i];
        }
        System.out.println("Reversed Stack:");
        for (int i = 0; i < n; i++) {
            System.out.print(stack2[i] + " ");
        }
    }
}
