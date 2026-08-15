package OOP;

public class maincar{
    public static void main(String[] args) {
        
        CAR bmw = new CAR(20,0,"Black" ,"bmw M3" );
        CAR chr = new CAR(20,0, "Blue","2020" );
        System.out.println("*******");
        System.out.println("BMW");
        System.out.println("*******");
        bmw.startEngine();
        bmw.Refuel(50);
        bmw.accelerate();
        bmw.brake();
        bmw.moveleft();
        bmw.display();
        bmw.stopEngine();
        System.out.println("*******");
        System.out.println("CHR");
        System.out.println("*******");
        chr.startEngine();
        chr.Refuel(200);
        chr.accelerate();
        chr.brake();
        chr.moveright();
        chr.display();
        chr.stopEngine();
    }
}

// STACK MEMORY                                   HEAP MEMORY
//
// +-------------------------------+              +---------------------------------------+
// |          main() Frame         |              | String[] Object (args)               |
// |-------------------------------|              | [ ]                                  |
// | args ------------------------ |------------->|                                       |
// |                               |              +---------------------------------------+
// | bmw ------------------------- |------------------------------+
// |                               |                              |
// | chr ------------------------- |--------------------+         |
// +-------------------------------+                    |         |
//                                                      |         |
//                                                      v         |
//                                        +---------------------------------------+
//                                        | Car Object #1 (bmw)                  |
//                                        |---------------------------------------|
//                                        | speed      : 20                       |
//                                        | fuel       : 50                       |
//                                        | color      : "Black"                  |
//                                        | direction  : "LEFT"                   |
//                                        | EnginOn    : true                     |
//                                        | variant    : "bmw M3"                 |
//                                        +---------------------------------------+
//                                                      ^
//                                                      |
//                                                      |
//                                        +---------------------------------------+
//                                        | Car Object #2 (chr)                  |
//                                        |---------------------------------------|
//                                        | speed      : 20                       |
//                                        | fuel       : 200                      |
//                                        | color      : "Blue"                   |
//                                        | direction  : "RIGHT"                  |
//                                        | EnginOn    : true                     |
//                                        | variant    : "2020"                   |
//                                        +---------------------------------------+