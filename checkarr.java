import java.util.Scanner;

public class checkarr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[3];
        boolean positive=true;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            if(arr[i]<0){
                positive=false;
            }
        }
        if(positive){
            System.out.println("all positive");
        }else{
            System.out.println("negative");
        }

    }
    
}
