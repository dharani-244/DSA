import java.util.Scanner;

public class countEven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int even=0,odd=0;
        System.out.println("enter elements :");
        int[] arr=new int[n];
        for(int i=0;i<=n;i++){
            if (arr[i]%2==0) {
                even++;
            }else{
                odd++;
            }
        }
        System.out.println(even);
        System.out.println(odd);
    }
    
}
