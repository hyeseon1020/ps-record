package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1274 {
    //커피숍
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
        BigInteger a = new BigInteger(next());
        BigInteger b = new BigInteger(next());
        int sa = Integer.parseInt(next());
        int sb = Integer.parseInt(next());
        int cup = Integer.parseInt(next());
        int count = 0;
        if (sa >= cup) {
            BigInteger stayA = BigInteger.valueOf((long) (sa - cup) * sb);
            BigInteger fromB = BigInteger.valueOf((long) cup * sb);
            BigInteger stayB = BigInteger.valueOf((long) (sb - cup) * sa);
            while (count <= 50) {
                count++;
                if (sb < cup || a.compareTo(b) > 0) {
                    break;
                }
                a = a.multiply(stayA).add(b.multiply(fromB));
                b = b.multiply(stayB);
            }
        }
        System.out.println(count == 0 || count > 50 ? "gg" : Integer.toHexString(count).toUpperCase(Locale.ROOT));
    }
}
