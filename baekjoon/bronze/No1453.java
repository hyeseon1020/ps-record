package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1453 {
    //피씨방 알바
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
        boolean[] occupied = new boolean[101];
        int rejected = 0;
        for (int i = 0; i < n; i++) {
            int seat = Integer.parseInt(next());
            if (occupied[seat]) {
                rejected++;
            } else {
                occupied[seat] = true;
            }
        }
        System.out.println(rejected);
    }
}

