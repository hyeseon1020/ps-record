package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1434 {
    //책정리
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
        int m = Integer.parseInt(next());
        int unused = 0;
        for (int i = 0; i < n; i++) {
            unused += Integer.parseInt(next());
        }
        for (int i = 0; i < m; i++) {
            unused -= Integer.parseInt(next());
        }
        System.out.println(unused);
    }
}
