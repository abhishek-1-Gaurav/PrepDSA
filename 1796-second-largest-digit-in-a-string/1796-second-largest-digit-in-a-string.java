/*
Approach: single pass
TC : O(n), only traversed the entire string once
SC : O(1), we only store two numbers regardless of the length of the string
Attempted : 1
*/

class Solution {
    public int secondHighest(String s) {
        int first = -1, second = -1;

        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int digit = c - '0';

                if(digit > first){
                    second = first;
                    first = digit;
                }
                else if( digit < first && digit > second){
                    second = digit;
                }
            }
        }
        return second;
    }
}