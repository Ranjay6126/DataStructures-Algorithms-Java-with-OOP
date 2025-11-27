10import java.util.Scanner;
public class sumnatural {
    public static void main(String args[]){
        Scanner SC = new Scanner(System.in);
        int n = SC.nextInt();
        int sum =  0;
        for(int i=0; i<=n; i++){
            sum = sum+i;
        }
        System.out.println(sum);
    }
    
}
