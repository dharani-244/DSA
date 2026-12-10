public class productArray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int[] res=new int[arr.length];
        int p;
        for(int i=0;i<arr.length;i++){
            p=i;
            int left=1;
            int right=1;
            for(int j=0;j<arr.length;j++){
                if(j<p){
                    left*=arr[j];
                }else if(j>p){
                    right*=arr[j];
                }
                res[i]=left*right;
            }
        }for(int i=0;i<arr.length;i++){
            System.out.print(res[i]+",");
        }
    }
    
}
