import java.util.Scanner;

public class Parray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size :");
        int n=sc.nextInt();                         //sc=o(1)  and tc=o(n)
        int[] arr=new int[n];
        System.out.println("enter array elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    }
    
}
