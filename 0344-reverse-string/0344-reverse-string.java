class Solution {
    public void reverseString(char[] s) {
        
        char temp;  // cause it will store s[start] and this start element will be a char
        int start = 0;  // variable that I will treat as a pointer
        int end = s.length - 1; // second varible I will treat as a pointer

        while(start < end)
        {
            temp = s[start];
            s[start] = s[end];
            s[end] = temp;

            start++;
            end--;
        }
    }
}