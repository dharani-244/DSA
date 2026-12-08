import java.util.Scanner;

public class max {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        while(n>0){
            int digit=n%10;
           if(count<digit){
            count=digit;
            
           }
           n/=10;
            
        }
        System.out.println(count);
    }
    
}
