import java.util.Scanner;

public class array3 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
       
        System.out.println("array elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter key value :");
         int key=sc.nextInt();
        
       for(int i=0;i<n;i++){
          if(arr[i]==key){
                System.out.println("key found :"+arr[i]);
               return;
            }
           
       }
        
    System.out.println("key not found");
        
       
    }
    
}
