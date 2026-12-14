package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1356 {
    //유진수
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
        for (int split = 1; split < s.length(); split++) {
            long left = 1;
            long right = 1;
            for (int i = 0; i < split; i++) {
                left *= s.charAt(i) - '0';
            }
            for (int i = split; i < s.length(); i++) {
                right *= s.charAt(i) - '0';
            }
            if (left == right) {
                System.out.println("YES");
                return;
            }
        }
        System.out.println("NO");
    }
}

