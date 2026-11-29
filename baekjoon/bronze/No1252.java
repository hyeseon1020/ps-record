package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1252 {
    // 이진수 덧셈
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
        BigInteger a = new BigInteger(next(), 2);
        BigInteger b = new BigInteger(next(), 2);
        System.out.println(a.add(b).toString(2));
    }

}
