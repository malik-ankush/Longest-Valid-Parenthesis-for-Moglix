class Solution {
    public int longestValidParentheses(String s) {
        int len = s.length();
        int[] positions = new int[len + 1];
        int index = 0;
        int answer = 0;
        positions[index] = -1;
        for (int i = 0; i < len; i++) {
            if (s.charAt(i) == '(') {
                index++;
                positions[index] = i;
            } else {
                index--;
                if (index == -1) {
                    index = 0;
                    positions[index] = i;
                } else {
                    int count = i - positions[index];
                    if (count > answer) {
                        answer = count;
                    }
                }
            }
        }

        return answer;
    }}
