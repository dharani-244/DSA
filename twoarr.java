import java.util.Scanner;

public class twoarr {
      public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[3];
        System.out.println("array elements :");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("array elements :");
        int[] arr2=new int[3];
          for(int i=0;i<arr2.length;i++){
            arr2[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr2.length;j++){
                System.out.println(arr[i]+","+arr2[j]);
            }
        }
    }
    
}
