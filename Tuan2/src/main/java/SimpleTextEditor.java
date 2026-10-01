import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Stack;

public class SimpleTextEditor {
    public static void main(String[] args) throws IOException {
        // Dùng BufferedReader để đọc dữ liệu cực nhanh và không bị trễ bộ đệm
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        String firstLine = reader.readLine();
        if (firstLine == null || firstLine.trim().isEmpty()) return;

        int q = Integer.parseInt(firstLine.trim());

        StringBuilder text = new StringBuilder();
        Stack<String> history = new Stack<>();

        for (int i = 0; i < q; i++) {
            String line = reader.readLine();
            if (line == null) break;

            StringTokenizer st = new StringTokenizer(line);
            if (!st.hasMoreTokens()) continue;

            int type = Integer.parseInt(st.nextToken());

            switch (type) {
                case 1: // Append
                    String w = st.nextToken();
                    history.push(text.toString());
                    text.append(w);
                    break;

                case 2: // Delete
                    int k = Integer.parseInt(st.nextToken());
                    history.push(text.toString());
                    text.delete(text.length() - k, text.length());
                    break;

                case 3: // Print
                    int printIndex = Integer.parseInt(st.nextToken());
                    System.out.println(text.charAt(printIndex - 1));
                    break;

                case 4: // Undo
                    if (!history.isEmpty()) {
                        text = new StringBuilder(history.pop());
                    }
                    break;
            }
        }
    }
}