class Solution {
    public String replaceDigits(String s) {

        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {

            char previousCharacter = arr[i - 1];

            int digit = arr[i] - '0';

            char shiftedCharacter = (char) (previousCharacter + digit);

            arr[i] = shiftedCharacter;
        }

        return new String(arr);
    }
}