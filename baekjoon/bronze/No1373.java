package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1373 {
    //2진수 8진수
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
        String s = next();
        StringBuilder result = new StringBuilder();
        int first = s.length() % 3;
        if (first == 0) {
            first = 3;
        }
        result.append(Integer.parseInt(s.substring(0, first), 2));
        for (int i = first; i < s.length(); i += 3) {
            int value = (s.charAt(i) - '0') * 4
                    + (s.charAt(i + 1) - '0') * 2
                    + s.charAt(i + 2) - '0';
            result.append(value);
        }
        System.out.println(result);
    }
}

