public class Copy_construction {
    public static void main(String args[]){

    Student s1 = new Student();
    s1.name = "sanjay";
    s1.roll = 333;
    s1.password ="aadfj";

    Student s2 = new Student(s1);
    s2.password ="aksdfj";
    }
}
class Student{
    String name;
    int roll;
    String password;

    // copy construction 
    Student (Student s1){
        this.name = s1.name;
        this.roll = s1.roll;
    }

    Student() {
        System.out.println("construction id called ...");
    }
    Student(String name){
        this.name = name;
    }
    Student(int roll){
        this.roll = roll;
    }
}
