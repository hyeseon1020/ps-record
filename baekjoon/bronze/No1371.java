package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1371 {
    //가장 많은 글자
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
        int[] count = new int[26];
        String line;
        while ((line = br.readLine()) != null) {
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (c >= 'a' && c <= 'z') {
                    count[c - 'a']++;
                }
            }
        }
        int max = 0;
        for (int value : count) {
            max = Math.max(max, value);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            if (count[i] == max) {
                sb.append((char) ('a' + i));
            }
        }
        System.out.println(sb);
    }
}
