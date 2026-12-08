import java.util.Scanner;

public class countArray {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the element :");
        int key=sc.nextInt();
        int count=0;
        System.out.println("array elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>key){
                count++;
            }
        }
        System.out.println("the elements are greater than "+key+" are "+count);
    }
    
}
