 class Burger {
    String name;
    String size;
    public Burger(String name, String size){
        this.name = name;
        this.size = size;
    }
    public void prepare(){
        System.out.println("Preparing Burger: " + name + " Size: " + size);
    }
}
