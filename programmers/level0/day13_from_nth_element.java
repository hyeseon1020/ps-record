package level0;

import java.util.Arrays;

public class day13_from_nth_element {
/*13day n번째 원소부터
정수 리스트 num_list와 정수 n이 주어질 때, n 번째 원소부터 마지막 원소까지의 모든 원소를 담은 리스트를 return하도록 solution 함수를 완성해주세요.
num_list	n	result
[2, 1, 6]	3	[6]
[5, 2, 1, 7, 5]	2	[2, 1, 7, 5]*/
    // 1. 작성하신 풀이 (Arrays.copyOfRange 활용 - 가장 간결하고 직관적인 정석 풀이!)
    static class SolutionMy {
        public int[] solution(int[] num_list, int n) {
            // 문제는 1번째 기준(n), 배열 인덱스는 0부터 시작하므로 시작 인덱스는 n - 1
            return Arrays.copyOfRange(num_list, n - 1, num_list.length);
        }
    }

    // 2. 다른 사람의 풀이 (배열 크기 계산 + 반복문 직접 대입)
    static class SolutionArray {
        public int[] solution(int[] num_list, int n) {
            int[] answer = new int[num_list.length - (n - 1)];

            for (int i = n - 1; i < num_list.length; i++) {
                answer[i - (n - 1)] = num_list[i];
            }

            return answer;
        }
    }

    // 3. 테스트 실행용 main 메서드
    public static void main(String[] args) {
        SolutionMy sol = new SolutionMy();

        // 테스트 케이스 1: num_list = [2, 1, 6], n = 3 -> 결과: [6]
        System.out.println("테스트 1 결과: " + Arrays.toString(sol.solution(new int[]{2, 1, 6}, 3)) + " (기대값: [6])");

        // 테스트 케이스 2: num_list = [5, 2, 1, 7, 5], n = 2 -> 결과: [2, 1, 7, 5]
        System.out.println("테스트 2 결과: " + Arrays.toString(sol.solution(new int[]{5, 2, 1, 7, 5}, 2)) + " (기대값: [2, 1, 7, 5])");
    }
}