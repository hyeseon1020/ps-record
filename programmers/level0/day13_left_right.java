package level0;

import java.util.Arrays;

public class day13_left_right {
/*왼쪽 오른쪽

문자열 리스트 str_list에는 "u", "d", "l", "r" 네 개의 문자열이 여러 개 저장되어 있습니다. str_list에서 "l"과 "r" 중 먼저 나오는 문자열이 "l"이라면 해당 문자열을 기준으로 왼쪽에 있는 문자열들을 순서대로 담은 리스트를, 먼저 나오는 문자열이 "r"이라면 해당 문자열을 기준으로 오른쪽에 있는 문자열들을 순서대로 담은 리스트를 return하도록 solution 함수를 완성해주세요. "l"이나 "r"이 없다면 빈 리스트를 return합니다.


str_list	result
["u", "u", "l", "r"]	["u", "u"]
["l"]	[]
*/
    // 1. 작성하신 풀이 ("l" 또는 "r"을 처음 만나자마자 범위 슬라이싱 후 즉시 반환 - 깔끔하고 효율적!)
    static class SolutionMy {
        public String[] solution(String[] str_list) {
            for (int i = 0; i < str_list.length; i++) {
                if ("l".equals(str_list[i])) {
                    return Arrays.copyOfRange(str_list, 0, i);
                }
                if ("r".equals(str_list[i])) {
                    return Arrays.copyOfRange(str_list, i + 1, str_list.length);
                }
            }
            return new String[]{};
        }
    }

    // 2. 인덱스 기록 후 분기 처리 풀이
    static class SolutionIndex {
        public String[] solution(String[] str_list) {
            for (int i = 0; i < str_list.length; i++) {
                String current = str_list[i];
                if ("l".equals(current)) {
                    return Arrays.copyOfRange(str_list, 0, i);
                } else if ("r".equals(current)) {
                    return Arrays.copyOfRange(str_list, i + 1, str_list.length);
                }
            }
            return new String[0];
        }
    }

    // 3. 테스트 실행용 main 메서드
    public static void main(String[] args) {
        SolutionMy sol = new SolutionMy();

        // 테스트 케이스 1: ["u", "u", "l", "r"] -> 결과: ["u", "u"]
        System.out.println("테스트 1 결과: " + Arrays.toString(sol.solution(new String[]{"u", "u", "l", "r"})) + " (기대값: [u, u])");

        // 테스트 케이스 2: ["l"] -> 결과: []
        System.out.println("테스트 2 결과: " + Arrays.toString(sol.solution(new String[]{"l"})) + " (기대값: [])");

        // 테스트 케이스 3: "r"이 먼저 나오는 경우 -> ["u", "r", "d", "l"] -> 결과: ["d", "l"]
        System.out.println("테스트 3 결과: " + Arrays.toString(sol.solution(new String[]{"u", "r", "d", "l"})) + " (기대값: [d, l])");

        // 테스트 케이스 4: "l"과 "r"이 모두 없는 경우 -> ["u", "d"] -> 결과: []
        System.out.println("테스트 4 결과: " + Arrays.toString(sol.solution(new String[]{"u", "d"})) + " (기대값: [])");
    }
}