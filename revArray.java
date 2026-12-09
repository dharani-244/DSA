import java.util.Scanner;

public class revArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("array elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();        //sc=o(1) tc=O(n)
        }
        System.out.println("reverse order :");
        for(int i=n-1;i>=0;i--){
            System.out.println(arr[i]);
        }

    }
    
}
