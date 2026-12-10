public class prefix {
    public static void main(String[] args) {
        int[] arr={2,3,4,5,6};
        int[] res=new int[arr.length];
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            res[i]=sum;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(res[i]+" ");
        }
    }    
}
