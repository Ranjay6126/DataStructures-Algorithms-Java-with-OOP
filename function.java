import java.util.Scanner;

public class function {
    public static void printMyName(String name){
        System.out.println(name);
        return;
    }
    public static void main(String arg[]){
        Scanner SC = new Scanner(System.in);
        String name = SC.next();

        printMyName(name); // call kiya function ko
    }
    
}
