package bronze;

import java.io.*;
import java.util.*;
import java.math.*;

public class No1296 {
    //팀이름정하기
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
        String name = next();
        int n = Integer.parseInt(next());
        String answer = "";
        int best = -1;
        for (int i = 0; i < n; i++) {
            String team = next();
            String combined = name + team;
            int[] count = new int[4];
            String love = "LOVE";
            for (int j = 0; j < combined.length(); j++) {
                int index = love.indexOf(combined.charAt(j));
                if (index >= 0) {
                    count[index]++;
                }
            }
            int score = 1;
            for (int j = 0; j < 4; j++) {
                for (int k = j + 1; k < 4; k++) {
                    score = score * (count[j] + count[k]) % 100;
                }
            }
            if (score > best || (score == best && team.compareTo(answer) < 0)) {
                best = score;
                answer = team;
            }
        }
        System.out.println(answer);
    }

}
