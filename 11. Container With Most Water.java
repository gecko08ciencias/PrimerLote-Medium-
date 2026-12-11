//11. Container With Most Water
class Solution {
    public int maxArea(int[] height) {
        int izq = 0;
        int der = height.length - 1;
        int maximo = 0;

        while (izq < der) {
            int area = (der - izq) * Math.min(height[izq], height[der]);

            if (area > maximo) {
                maximo = area;
            }

            if (height[izq] < height[der]) {
                izq++;
            } else {
                der--;
            }
        }

        return maximo;
    }
}
