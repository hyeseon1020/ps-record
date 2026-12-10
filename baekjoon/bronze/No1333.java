package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1333 {
    //부재중 전화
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
        int l = Integer.parseInt(next());
        int d = Integer.parseInt(next());
        int end = n * l + (n - 1) * 5;
        for (int t = d; ; t += d) {
            if (t >= end || t % (l + 5) >= l) {
                System.out.println(t);
                break;
            }
        }
    }
}
