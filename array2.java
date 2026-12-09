import java.util.Scanner;

public class array2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int largest=0;          //sc=O(1)  tc=O(n)

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println("largest :"+largest);
        
    }
    
}
