package Constructors;

public class main {
    public static void main(String[] args) {
        students student1 = new students("Rameen",21,3.7);
        students student2 = new students("muzammil" , 18 , 3.2);
        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.gpa);
        System.out.println(student1.isEnrolled);
        
        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.gpa);
        System.out.println(student2.isEnrolled);
        student1.Study();
        student2.Study();
        }
}
