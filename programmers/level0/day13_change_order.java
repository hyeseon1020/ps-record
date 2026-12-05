package level0;

import java.util.Arrays;

public class day13_change_order {
/*순서바꾸기
정수 리스트 num_list와 정수 n이 주어질 때, num_list를 n 번째 원소 이후의 원소들과 n 번째까지의 원소들로 나눠 n 번째 원소 이후의 원소들을 n 번째까지의 원소들 앞에 붙인 리스트를 return하도록 solution 함수를 완성해주세요.

num_list	n	result
[2, 1, 6]	1	[1, 6, 2]
[5, 2, 1, 7, 5]	3	[7, 5, 5, 2, 1]
*/
    // 1. 작성하신 풀이 (n부터 시작해 끝에 닿으면 0으로 돌아가며 순회 - 원본 배열 n 변형 주의)
    static class SolutionMy {
        public int[] solution(int[] num_list, int n) {
            int[] answer = new int[num_list.length];

            for (int i = 0; i < num_list.length; i++) {
                if (n == num_list.length) {
                    n = 0;
                }
                answer[i] = num_list[n];
                n++;
            }
            return answer;
        }
    }

    // 2. 두 구간 분리 복사 풀이 (n번째 이후 원소 -> n번째까지 원소 순서로 명확히 분리)
    static class SolutionSplitLoop {
        public int[] solution(int[] num_list, int n) {
            int[] answer = new int[num_list.length];
            int idx = 0;

            // 1. n번째 이후 원소(인덱스 n ~ 끝) 먼저 담기
            for (int i = n; i < num_list.length; i++) {
                answer[idx++] = num_list[i];
            }

            // 2. n번째까지의 원소(인덱스 0 ~ n - 1) 뒤에 붙이기
            for (int i = 0; i < n; i++) {
                answer[idx++] = num_list[i];
            }

            return answer;
        }
    }

    // 3. System.arraycopy 활용 풀이 (두 부분 배열을 잘라 이어 붙이기)
    static class SolutionArrayCopy {
        public int[] solution(int[] num_list, int n) {
            int[] afterN = Arrays.copyOfRange(num_list, n, num_list.length);
            int[] upToN = Arrays.copyOfRange(num_list, 0, n);

            int[] answer = new int[num_list.length];
            System.arraycopy(afterN, 0, answer, 0, afterN.length);
            System.arraycopy(upToN, 0, answer, afterN.length, upToN.length);

            return answer;
        }
    }

    // 4. 2배 길이 배열 복사 후 슬라이싱 풀이
    static class SolutionDoubleCopy {
        public int[] solution(int[] numList, int n) {
            int[] copy = Arrays.copyOf(numList, numList.length * 2);

            System.arraycopy(numList, 0, copy, numList.length, numList.length);
            return Arrays.copyOfRange(copy, n, n + numList.length);
        }
    }

    // 5. 테스트 실행용 main 메서드
    public static void main(String[] args) {
        SolutionMy sol = new SolutionMy();

        // 테스트 케이스 1: num_list = [2, 1, 6], n = 1 -> 결과: [1, 6, 2]
        System.out.println("테스트 1 결과: " + Arrays.toString(sol.solution(new int[]{2, 1, 6}, 1)) + " (기대값: [1, 6, 2])");

        // 테스트 케이스 2: num_list = [5, 2, 1, 7, 5], n = 3 -> 결과: [7, 5, 5, 2, 1]
        System.out.println("테스트 2 결과: " + Arrays.toString(sol.solution(new int[]{5, 2, 1, 7, 5}, 3)) + " (기대값: [7, 5, 5, 2, 1])");
    }
}