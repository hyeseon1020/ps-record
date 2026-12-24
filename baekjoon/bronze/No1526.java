package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1526 {
    //가장 큰 금민수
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
        while (true) {
            String s = String.valueOf(n);
            boolean valid = true;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) != '4' && s.charAt(i) != '7') {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                System.out.println(n);
                break;
            }
            n--;
        }
    }
}
