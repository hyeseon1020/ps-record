package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1592 {
    //영식이와 친구들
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
        int m = Integer.parseInt(next());
        int l = Integer.parseInt(next());
        int[] count = new int[n];
        int current = 0;
        int passes = 0;
        while (true) {
            count[current]++;
            if (count[current] == m) {
                break;
            }
            current = (current + (count[current] % 2 == 1 ? l : n - l)) % n;
            passes++;
        }
        System.out.println(passes);
    }
}
