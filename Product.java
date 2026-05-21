public class Product {

    public int maxProduct(int[] nums) {

        int currentMin = nums[0];
        int currentMax = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int num = nums[i];

            // Swap when negative
            if (num < 0) {
                int temp = currentMax;
                currentMax = currentMin;
                currentMin = temp;
            }

            // Update max product
            currentMax = Math.max(num, currentMax * num);

            // Update min product
            currentMin = Math.min(num, currentMin * num);

            // Update final result
            result = Math.max(result, currentMax);
        }

        return result;
    }
}