package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1672 {
    //DNA 해독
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
        String s = next();
        String bases = "AGCT";
        String[] table = {"ACAG", "CGTA", "ATCG", "GAGT"};
        char result = s.charAt(n - 1);
        for (int i = n - 2; i >= 0; i--) {
            result = table[bases.indexOf(s.charAt(i))].charAt(bases.indexOf(result));
        }
        System.out.println(result);
    }
}
