package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1350 {
    //진짜 공간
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
        long[] sizes = new long[n];
        for (int i = 0; i < n; i++) {
            sizes[i] = Long.parseLong(next());
        }
        long cluster = Long.parseLong(next());
        long total = 0;
        for (long size : sizes) {
            total += (size + cluster - 1) / cluster * cluster;
        }
        System.out.println(total);
    }
}
