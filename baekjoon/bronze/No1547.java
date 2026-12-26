package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1547 {
    //공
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
        int m = Integer.parseInt(next());
        int ball = 1;
        for (int i = 0; i < m; i++) {
            int x = Integer.parseInt(next());
            int y = Integer.parseInt(next());
            if (ball == x) {
                ball = y;
            } else if (ball == y) {
                ball = x;
            }
        }
        System.out.println(ball);
    }
}
