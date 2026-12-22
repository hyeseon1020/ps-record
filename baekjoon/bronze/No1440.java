package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1440 {
    //타임머신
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
        String[] parts = next().split(":");
        int[] value = new int[3];
        for (int i = 0; i < 3; i++) {
            value[i] = Integer.parseInt(parts[i]);
        }
        int count = 0;
        for (int h = 0; h < 3; h++) {
            for (int m = 0; m < 3; m++) {
                if (m == h) {
                    continue;
                }
                int s = 3 - h - m;
                if (value[h] >= 1 && value[h] <= 12 && value[m] <= 59 && value[s] <= 59) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}

