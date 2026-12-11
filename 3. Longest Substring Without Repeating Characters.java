//3. Longest Substring Without Repeating Characters
class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> letras = new HashMap<>();
        int izq = 0;
        int maximo = 0;

        for (int der = 0; der < s.length(); der++) {
            char c = s.charAt(der);

            if (letras.containsKey(c) && letras.get(c) >= izq) {
                izq = letras.get(c) + 1;
            }

            letras.put(c, der);

            if (der - izq + 1 > maximo) {
                maximo = der - izq + 1;
            }
        }

        return maximo;
    }
}
