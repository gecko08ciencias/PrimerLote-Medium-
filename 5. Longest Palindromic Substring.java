//5. Longest Palindromic Substring

class Solution {
    public String longestPalindrome(String s) {
        int inicio = 0;
        int fin = 0;

        for (int i = 0; i < s.length(); i++) {
            int impar = expandir(s, i, i);
            int par = expandir(s, i, i + 1);
            int largo = Math.max(impar, par);

            if (largo > fin - inicio + 1) {
                inicio = i - (largo - 1) / 2;
                fin = i + largo / 2;
            }
        }

        return s.substring(inicio, fin + 1);
    }

    private int expandir(String s, int izq, int der) {
        while (izq >= 0 && der < s.length() && s.charAt(izq) == s.charAt(der)){
             izq--;
             der++;
            }
         return der - izq - 1;
    }
}
