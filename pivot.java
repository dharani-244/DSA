public class pivot {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        int p;
        for(int i=1; i<=arr.length-2;i++){
            p=i;
            int leftsum=0;
            int right=0;
            for(int j=0;j<p;j++){
                leftsum+=arr[j];
            }
             for(int j=p+1;j<arr.length;j++){
                right+=arr[j];
            }
            if(leftsum==right){
                System.out.println(p);
            }
            
        }
    }
    
}
