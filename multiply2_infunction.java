import java.util.*;
public class multiply2_infunction {
    public static int CalculateProduct(int a, int b){
        int pro = a * b;
        return pro; 
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int pro = CalculateProduct (a,b);
        System.out.println("multiple of two no is:"+ CalculateProduct(a,b));

    }
}
