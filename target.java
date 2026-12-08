import java.util.Scanner;

public class target {
      public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size :");
        int n=sc.nextInt();
        int count=0;
     
        int[] arr=new int[n];
        
        System.out.println("array elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        
        }
        System.out.println("enter target :");
        int tar=sc.nextInt();
         for(int i=1;i<n;i++){
            for(int j=1;j<n;j++){
                if((arr[i]+arr[j])==tar){
                    count++;
                }
            }
            
        }
        System.out.println("count of target pairs :"+count);
       
        
    }
    
}
