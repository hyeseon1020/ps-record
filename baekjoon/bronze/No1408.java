package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1408 {
    //24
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
        int start = seconds(next());
        int finish = seconds(next());
        int remain = (finish - start + 86400) % 86400;
        if (remain == 0) {
            remain = 86400;
        }
        System.out.printf("%02d:%02d:%02d%n", remain / 3600, remain / 60 % 60, remain % 60);
    }

    private static int seconds(String time) {
        String[] split = time.split(":");
        return Integer.parseInt(split[0]) * 3600 + Integer.parseInt(split[1]) * 60 + Integer.parseInt(split[2]);
    }
}
