//7. Reverse Integer

class Solution {
    public int reverse(int x) {
        int resultado = 0;

        while (x != 0) {
            int digito = x % 10;
            x = x / 10;

            if (resultado > Integer.MAX_VALUE / 10 || resultado < Integer.MIN_VALUE / 10) {
                return 0;
            }

            resultado = resultado * 10 + digito;
        }

        return resultado;
    }
}
