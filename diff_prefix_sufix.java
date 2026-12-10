public class diff_prefix_sufix {
    public static void main(String[] args) {
         int[] arr = {1, 2, 3, 4, 5};

        int totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;
        int minDiff = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < arr.length; i++) {

            int rightSum = totalSum - leftSum - arr[i];

            int diff = Math.abs(leftSum - rightSum);

            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }

            leftSum += arr[i];
        }

        System.out.println("Index = " + minIndex);
        System.out.println("Minimum Difference = " + minDiff);
    }
    
}
