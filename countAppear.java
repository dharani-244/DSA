import java.util.Scanner;

public class countAppear {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int count=0;
        System.out.println("enter value :");
        int key=sc.nextInt();
        System.out.println("enter size :");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]==key){
                count++;
            }
        }
        System.out.println(count);
    }
    
}
