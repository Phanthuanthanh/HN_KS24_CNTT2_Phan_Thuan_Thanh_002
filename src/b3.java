import java.util.Scanner;
import java.util.Stack;

public class b3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Nhập chuỗi
        System.out.print("Nhập chuỗi: ");
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("Chuỗi không được để rỗng");
            return;
        }

        Stack<Character> stack = new Stack<>();
        boolean hopLe = true;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // Nếu là dấu mở
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            // Nếu là dấu đóng
            else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    hopLe = false;
                    break;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    hopLe = false;
                    break;
                }
            }
        }

        // Kết quả
        if (hopLe && stack.isEmpty()) {
            System.out.println("Chuỗi hợp lệ");
        } else {
            System.out.println("Chuỗi không hợp lệ");
        }
    }
}
