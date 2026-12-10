public class left_right_sum {
    public static void main(String[] args) {
         int[] arr={1,3,6,2,2};
        int pivot=0;
        for(int i=0;i<arr.length;i++){
            pivot=i;
            int left=0;
            int right=0;
            for(int j=0;j<pivot;j++){
                left+=arr[j];
            }
            for(int j=pivot+1;j<arr.length;j++){
                right+=arr[j];
               
            }
             System.out.println("Index " + i +
                    " -> Left Sum = " + left +
                    ", Right Sum = " + right);
        }
    }
    
}
