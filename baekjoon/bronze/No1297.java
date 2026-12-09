package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1297 {
    //TV 크기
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
        double d = Double.parseDouble(next());
        double h = Double.parseDouble(next());
        double w = Double.parseDouble(next());
        double ratio = d / Math.sqrt(h * h + w * w);
        System.out.println((int) (h * ratio) + " " + (int) (w * ratio));
    }
}
