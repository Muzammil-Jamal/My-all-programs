package OOP;

public class calculator {
    // attributes 
    private double a;
    private double b;
    // constructor
    public calculator(double a, double b){
        this.a = a;
        this.b = b;
    }
    public double add(){
        return a + b; 
    }
    public double sub() {
        return a - b;
    }
    public double mult() {
        return a * b;
    }
    public double div(){
        if (b == 0) {
            System.out.println("can not divide, b can't be 0");
            return 0;
        }
        return a/b;
    }
    public double mod(){
        if (b == 0) {
            System.out.println("can not perfrom modulus, b can't be 0");
            return 0;
        }
        return a%b;
    }
    public double power(){
        return Math.pow(a, b);
    }
    public double average(){
        return (a+b)/2;
    }
    public double max(){
        if (a>b) {
            return a;
        }
        else {
            return b;
        } 
    }
    public double addition(double...numbers){
        double sum = 0 ;
        for(int i = 0; i < numbers.length ; i++){
            sum = sum + numbers[i];
        }
        return sum;
    }
    public void display(){
        System.out.println("addition: "+ add()+"\nsubtraction: "+sub()+"\nmultiplication: "+mult()+"\ndivision: "+div()+"\nmodulus: "+mod()+"\nPower: "+power()+"\naverage: "+average());
    }
}
