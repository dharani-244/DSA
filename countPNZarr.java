import java.util.Scanner;

public class countPNZarr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int positive=0,negitive=0,zero=0;
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]<0){
                negitive++;         //sc=O(1) tc=O(n)
            }
            else if(arr[i]>0){
                positive++;
            }else{
                zero++;
            }
        }
        System.out.println(positive);
        System.out.println(negitive);
        System.out.println(zero);
        
    }
    
}
