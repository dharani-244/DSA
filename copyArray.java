import java.util.Arrays;
import java.util.Scanner;

public class copyArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];           //sc=O(n) tc=O(n)
        System.out.println("enter elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int[] res=Arrays.copyOf(arr, n);
        System.out.println("copied array :");
        for(int i=0;i<n;i++){
            System.out.println(res[i]);
        }
        
        
    }
    
}
