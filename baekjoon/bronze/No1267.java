package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1267 {
    //핸드폰요금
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
        int y = 0;
        int m = 0;
        for (int i = 0; i < n; i++) {
            int time = Integer.parseInt(next());
            y += (time / 30 + 1) * 10;
            m += (time / 60 + 1) * 15;
        }
        if (y < m) {
            System.out.println("Y " + y);
        } else if (m < y) {
            System.out.println("M " + m);
        } else {
            System.out.println("Y M " + y);
        }
    }
}
