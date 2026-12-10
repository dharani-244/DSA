public class split_array {
    public static void main(String[] args) {
        int[] arr={1,2,3,3,3};
        int totalsum=0;
        for(int i=0;i<arr.length;i++){
            totalsum+=arr[i];
        }
        boolean found=false;
        int leftsum=0;
        for(int i=0;i<arr.length-1;i++){
            leftsum+=arr[i];
            int rightsum=totalsum-leftsum;
            if(leftsum==rightsum){
                found=true;
                System.out.println("split array at index "+i);
                break;
            }
        }
        if(found){
            System.out.println("Array can be divided into two equal sum parts");
        }else{
             System.out.println("Array cannot be divided into two equal sum parts");
        }
    }
    
}
