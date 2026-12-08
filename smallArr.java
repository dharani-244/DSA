import java.util.Scanner;

public class smallArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        
        System.out.println("array elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        
        }
        int smll=arr[0];
        for(int i=1;i<n;i++){
            if(smll>arr[i]){
                smll=arr[i];
            }
        }
        System.out.println("smallest array :"+smll);
    }
    
}
