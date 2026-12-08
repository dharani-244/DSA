import java.util.Scanner;

public class compare {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
    
        int[] arr=new int[n];
        
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i]==arr[j]){
                    System.out.println("matching elements are "+arr[i]+","+arr[j]);
                    return;
                }
                else{
                    System.out.println("no matching ");
                }
            }
            
        }
        
    }
    
}
