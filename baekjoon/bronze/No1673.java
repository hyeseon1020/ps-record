package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1673 {
    //치킨 쿠폰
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
        String token;
        while ((token = next()) != null) {
            int n = Integer.parseInt(token);
            int k = Integer.parseInt(next());
            int total = n;
            while (n >= k) {
                int free = n / k;
                total += free;
                n = free + n % k;
            }
            sb.append(total).append('\n');
        }
        System.out.print(sb);
    }
}
