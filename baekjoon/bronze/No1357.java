package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1357 {
    //뒤집힌 덧셈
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
        int a = reverse(Integer.parseInt(next()));
        int b = reverse(Integer.parseInt(next()));
        System.out.println(reverse(a + b));
    }

    private static int reverse(int number) {
        return Integer.parseInt(new StringBuilder(String.valueOf(number)).reverse().toString());
    }
}
