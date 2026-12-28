package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1551 {
    //수열의 변화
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
        int k = Integer.parseInt(next());
        String[] values = next().split(",");
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(values[i]);
        }
        for (int t = 0; t < k; t++) {
            for (int i = 0; i < n - t - 1; i++) {
                a[i] = a[i + 1] - a[i];
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n - k; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(a[i]);
        }
        System.out.println(sb);
    }
}
