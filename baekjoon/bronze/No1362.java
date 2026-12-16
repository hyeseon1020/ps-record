package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1362 {
    //펫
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
        int scenario = 1;
        StringBuilder result = new StringBuilder();
        while (true) {
            int ideal = Integer.parseInt(next());
            int weight = Integer.parseInt(next());
            if (ideal == 0 && weight == 0) {
                break;
            }
            while (true) {
                String action = next();
                int amount = Integer.parseInt(next());
                if (action.equals("#")) {
                    break;
                }
                if (weight > 0) {
                    weight += action.equals("F") ? amount : -amount;
                }
            }
            String status = weight <= 0 ? "RIP" :
                    (weight * 2 > ideal && weight < ideal * 2 ? ":-)" : ":-(");
            result.append(scenario++).append(' ').append(status).append('\n');
        }
        System.out.print(result);
    }
}
