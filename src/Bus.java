 class Bus extends Vehicle {
    void needFuel(){
        System.out.println("Bus needs fuel");
    }

     @Override
     void start() {
         System.out.println("Bus is starting");
     }
 }
