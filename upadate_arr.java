import java.util.Scanner;

public class upadate_arr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={1,2,3,4};
        int[] res=new int[arr.length];
        res[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            res[i]=res[i-1]+arr[i];
        }
        System.out.println("enter index :");
        int index=sc.nextInt();
        System.out.println("enter value :");
        arr[index]=sc.nextInt();
        res[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            res[i]=res[i-1]+arr[i];
        }
           System.out.println();
        System.out.println("Enter L and R:");
        int l = sc.nextInt();
        int r = sc.nextInt();
        int sum;
        if(l == 0) {
            sum = res[r];
        } else {
            sum = res[r] - res[l-1];
        }
        System.out.println("Range Sum: " + sum);

    }
    
}
