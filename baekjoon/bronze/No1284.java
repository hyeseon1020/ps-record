package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1284 {
    //집주소
    private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private static StringTokenizer st;

    private static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            String n = next();
            if (n.equals("0")) {
                break;
            }
            int width = n.length() + 1;
            for (int i = 0; i < n.length(); i++) {
                char c = n.charAt(i);
                width += c == '1' ? 2 : c == '0' ? 4 : 3;
            }
            sb.append(width).append('\n');
        }
        System.out.print(sb);
    }

}
