 class MainBurger {
     public static void main(String[] args) {
         Burger beefBurger = new BeefBurger("Cheese Burger", "Large", "Spicy", 250);
         beefBurger.prepare();
         Burger veggieBurger = new VeggieBurger("Veggie Delight", "Medium", "Herb", 180);
         veggieBurger.prepare();
     }
}
