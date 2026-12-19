package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1392 {
    //노래 악보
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
        int n = Integer.parseInt(next());
        int q = Integer.parseInt(next());
        int[] end = new int[n];
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += Integer.parseInt(next());
            end[i] = total;
        }
        StringBuilder sb = new StringBuilder();
        while (q-- > 0) {
            int time = Integer.parseInt(next());
            for (int i = 0; i < n; i++) {
                if (time < end[i]) {
                    sb.append(i + 1).append('\n');
                    break;
                }
            }
        }
        System.out.print(sb);
    }
}
