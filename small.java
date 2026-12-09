import java.util.Scanner;

public class small {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int small=arr[0];          //sc=O(1)  tc=O(n)

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]<small){
                small=arr[i];
            }
        }
        System.out.println("largest :"+small);
        
    }
    
}
