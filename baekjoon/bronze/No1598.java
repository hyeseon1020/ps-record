package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1598 {
    //꼬리를 무는 숫자 나열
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
        int a = Integer.parseInt(next()) - 1;
        int b = Integer.parseInt(next()) - 1;
        System.out.println(Math.abs(a / 4 - b / 4) + Math.abs(a % 4 - b % 4));
    }
}
