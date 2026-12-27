package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1550 {
    //16진수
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
        System.out.println(Integer.parseInt(next(), 16));
    }
}
