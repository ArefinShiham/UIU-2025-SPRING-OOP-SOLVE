 class VehicleTest {
     public static void main(String[] args) {
         Vehicle bus = new Bus();
         bus.start();
         Bus b = (Bus) bus;
         b.needFuel();
         Vehicle cycle = new Cycle();
         cycle.move();
         Cycle c = (Cycle) cycle;
         c.pedal();
     }
}
