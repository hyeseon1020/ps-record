package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1247 {
    //부호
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
        for (int t = 0; t < 3; t++) {
            int n = Integer.parseInt(next());
            BigInteger sum = BigInteger.ZERO;
            for (int i = 0; i < n; i++) {
                sum = sum.add(new BigInteger(next()));
            }
            sb.append(sum.signum() > 0 ? "+" : sum.signum() < 0 ? "-" : "0").append('\n');
        }
        System.out.print(sb);
    }

}
