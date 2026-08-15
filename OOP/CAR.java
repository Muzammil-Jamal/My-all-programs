package OOP;

public class CAR {
    // attributes 
    private String color;
    private int speed;
    private boolean EnginOn;
    private String direction;
    private int fuel;
    private String variant_of_car;
    // functions or constructors
    public CAR(int speed ,int fuel  ,String color , String variant_of_car ){       // constructor
        this.speed = speed;
        this.fuel = fuel;
        this.color = color;
        this.variant_of_car = variant_of_car;
    }
    public void startEngine(){
        if (speed>0) {
            EnginOn = true;
            System.out.println("Engine started: "+EnginOn);
        }
    }
    public void Refuel(int amount){
        fuel = amount; 
    }
    public void accelerate(){
        speed = speed + 10;
    }
    public void brake(){
        if (speed>=10) {
         speed = speed - 10;   
        }
        else{
            speed = 0;
        }
    }
    public void moveleft(){
        direction = "LEFT";
    }
    public void moveright(){
        direction = "RIGHT";
    }
    public void stopEngine(){
         if (speed == 0) {
            System.out.println("Engine stopped: True");
        }
        else{
            System.out.println("Engine stopped: False");
        }
    }
    
    public void display(){
        System.out.println("Speed: "+speed+"\nFuel is: "+ fuel +"L"+"\nDirection: "+direction+"\nColor of car: "+color+"\nVariant of Car: "+variant_of_car);
    }
}
