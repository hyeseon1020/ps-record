package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1524 {
    //세준세비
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
        int t = Integer.parseInt(next());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(next());
            int m = Integer.parseInt(next());
            int sejun = 0;
            int sebi = 0;
            for (int i = 0; i < n; i++) {
                sejun = Math.max(sejun, Integer.parseInt(next()));
            }
            for (int i = 0; i < m; i++) {
                sebi = Math.max(sebi, Integer.parseInt(next()));
            }
            sb.append(sejun >= sebi ? 'S' : 'B').append('\n');
        }
        System.out.print(sb);
    }
}

