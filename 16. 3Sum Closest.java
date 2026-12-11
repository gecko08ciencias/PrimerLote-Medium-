//16. 3Sum Closest


class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int cercana = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {
            int izq = i + 1;
            int der = nums.length - 1;

            while (izq < der) {
                int suma = nums[i] + nums[izq] + nums[der];

                if(Math.abs(suma - target) < Math.abs(cercana - target)){
                    cercana = suma;
                }
                

                if (suma == target) {
                    return suma;
                } else if (suma < target) {
                    izq++;
                } else {
                    der--;
                }
            }
        }

        return cercana;
    }
}
