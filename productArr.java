public class productArr {
    public static void main(String[] args) {
        int[] arr={2,4,6,8};
        int product=1;
        for(int i=0;i<arr.length;i++){
            product*=arr[i];
        }
        for(int num:arr){
            System.out.print(product/num+" ");
        }
    }
    
}
