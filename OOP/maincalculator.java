package OOP;

public class maincalculator {
    public static void main(String[] args) {
        calculator casio = new calculator(20,10);
        calculator casio_1 = new calculator(25,5);
        System.out.println("***************");
        System.out.println("Casio");
        System.out.println("***************");
        System.out.println("Addition of multiple numbers: " + casio.addition(1,3,5,7,10,19,25));
        casio.display();


        System.out.println("***************");
        System.out.println("Casio 1");
        System.out.println("***************");
        System.out.println("Addition of multiple numbers: " + casio_1.addition(1,3,5,7,10,19,25));
        casio_1.display();
    }
}

// STACK MEMORY                                     HEAP MEMORY
//
// +-------------------------------+               +-----------------------------------------+
// |          main() Frame         |               | String[] Object (args)                 |
// |-------------------------------|               | [ ]                                    |
// | args ------------------------ |-------------> |                                         |
// |                               |               +-----------------------------------------+
// | casio ----------------------- |------------------------------+
// |                               |                              |
// | casio_1 --------------------- |--------------------+         |
// +-------------------------------+                    |         |
//                                                      |         |
//                                                      v         |
//                                        +-----------------------------------------+
//                                        | Calculator Object #1 (casio)           |
//                                        |-----------------------------------------|
//                                        | a : 20                                 |
//                                        | b : 10                                 |
//                                        +-----------------------------------------+
//                                                      ^
//                                                      |
//                                                      |
//                                        +-----------------------------------------+
//                                        | Calculator Object #2 (casio_1)         |
//                                        |-----------------------------------------|
//                                        | a : 25                                 |
//                                        | b : 5                                  |
//                                        +-----------------------------------------+
