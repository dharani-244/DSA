import java.util.Scanner;

public class secondArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int small=Integer.MAX_VALUE; 
        int scond=Integer.MAX_VALUE;         //sc=O(1)  tc=O(n)

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]<small){
                scond=small;
                small=arr[i];
                
            }else if(arr[i]<scond && arr[i]>small){
                scond=arr[i];
            }
        }
        System.out.println("second smallest :"+scond);
        
    }
    
}
