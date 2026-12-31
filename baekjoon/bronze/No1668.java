package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1668 {
    //트로피 진열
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
        int[] heights = new int[n];
        for (int i = 0; i < n; i++) {
            heights[i] = Integer.parseInt(next());
        }
        int left = 0;
        int right = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (heights[i] > max) {
                left++;
                max = heights[i];
            }
        }
        max = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (heights[i] > max) {
                right++;
                max = heights[i];
            }
        }
        System.out.println(left);
        System.out.println(right);
    }
}
