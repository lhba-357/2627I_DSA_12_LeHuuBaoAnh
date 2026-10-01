import java.util.Scanner;
import java.util.Stack;

public class BracketChecker {

    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            // Nếu là ngoặc mở, đẩy vào stack
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }
            // Nếu là ngoặc đóng
            else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                        (c == ']' && top != '[') ||
                        (c == '}' && top != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chuỗi biểu thức cần kiểm tra: ");
        String input = scanner.nextLine();

        if (isValid(input)) {
            System.out.println("-> Biểu thức HỢP LỆ (đúng quy tắc ngoặc).");
        } else {
            System.out.println("-> Biểu thức KHÔNG HỢP LỆ.");
        }

        scanner.close();
    }
}
