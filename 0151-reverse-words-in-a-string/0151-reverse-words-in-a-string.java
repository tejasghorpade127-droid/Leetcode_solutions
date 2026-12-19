class Solution {
    public String reverseWords(String s) {
        int N=s.length();

    int i = 0;
    int j = N - 1;

    // Remove leading spaces
    while(i < N && s.charAt(i) == ' ') {
        i++;
    }

    // Remove trailing spaces
    while(j >= 0 && s.charAt(j) == ' ') {
        j--;
    }

    StringBuilder sb = new StringBuilder();

    // Copy characters and remove extra spaces
    while(i <= j) {

        if(s.charAt(i) != ' ') {
            sb.append(s.charAt(i));
        }
        else if(sb.length() > 0 && sb.charAt(sb.length()-1) != ' ') {
            sb.append(' ');
        }

        i++;
    }

    // Reverse complete StringBuilder
    int k = 0;
    int l = sb.length() - 1;

    while(k < l) {

        char temp = sb.charAt(k);

        sb.setCharAt(k, sb.charAt(l));
        sb.setCharAt(l, temp);

        k++;
        l--;
    }

    // Reverse individual words
    int a = 0;

    while(a < sb.length()) {

        int b = a;

        while(b < sb.length() && sb.charAt(b) != ' ') {
            b++;
        }

        int x = a;
        int y = b - 1;

        while(x < y) {

            char temp = sb.charAt(x);

            sb.setCharAt(x, sb.charAt(y));
            sb.setCharAt(y, temp);

            x++;
            y--;
        }

        a = b + 1;
    }

    return sb.toString();
    }
}