import java.util.Scanner;

public class avgArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();                 //sc=o(1) tc=O(n)
        int[] arr=new int[n];
        int sum=0;
        System.out.println("array elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            sum+=arr[i];
        }
        int avg=sum/n;
        System.out.println("average of array :"+avg);
    }
    
}
