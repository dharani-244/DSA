public class subArrayP {
    public static void main(String[] args) {
        
        int[] arr={2,3,7,8,34};
       
        int[] res=new int[arr.length];
        res[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            res[i]=arr[i]+res[i-1];
        }
        int l=1;
        int r=3;
        int sum;
        if(l==0){
            sum=res[r];
        }else{
            sum=res[r]-res[l-1];
        }
        System.out.println(sum);
       

    }
    
}
