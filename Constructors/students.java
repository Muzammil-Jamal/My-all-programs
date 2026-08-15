package Constructors;

public class students {
    String name;
    int age;
    double gpa;
    boolean isEnrolled;
    students (String naaaam, int umer , double gpabhai){
        name = naaaam;
        this.age = umer;
        this.gpa = gpabhai;
        this.isEnrolled = true;
    }
    void Study(){
        System.out.println(this.name+"is studying");
    }
    
}
