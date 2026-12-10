public class max_suffix {
    public static void main(String[] args) {
         int[] arr = {2, 3, -1, 4, 5};

        int suffixSum = 0;
        int maxsuffixSum = Integer.MIN_VALUE;

        for (int i = arr.length-1; i >=0; i--) {
            suffixSum += arr[i];

            if (suffixSum > maxsuffixSum) {
                maxsuffixSum = suffixSum;
            }
        }

        System.out.println("Maximum Prefix Sum = " + maxsuffixSum);
    }
    
}
