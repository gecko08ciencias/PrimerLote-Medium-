//8. String to Intege

class Solution {
    public int myAtoi(String s) {
        int i = 0;
        int signo = 1;
        int resultado = 0;

        
        while (i < s.length() && s.charAt(i) == ' ') {
            i++;
        }

        
        if (i < s.length() && (s.charAt(i) == '-' || s.charAt(i) == '+')) {
            if (s.charAt(i) == '-') {
                signo = -1;
            }
            i++;
        }

        
        while (i < s.length() && Character.isDigit(s.charAt(i))) {
            int digito = s.charAt(i) - '0';

            if (resultado > Integer.MAX_VALUE / 10 ||
               (resultado == Integer.MAX_VALUE / 10 && digito > 7)) {
                return signo == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            resultado = resultado * 10 + digito;
            i++;
        }

        return resultado * signo;
    }
}
