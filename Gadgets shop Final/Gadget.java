public class Gadget {
    private final String model;
    private final double price;
    private final int weight;
    private final String size;
    
    public Gadget(String model, double price, int weight, String size) {
        this.model = model;
        this.price = price;
        this.weight = weight;
        this.size = size;
    }
    
    public String getName() { return model; } 
    public double getPrice() { return price; }
    public int getWeight() { return weight; }
    public String getSize() { return size; }
    
    @Override
    public String toString() { return "Gadget{model='" + model + "'}"; }
    
    public void display() {
        System.out.println("Model: " + model);
        System.out.println("Price: £" + price);
        System.out.println("Weight: " + weight + "g");
        System.out.println("Size: " + size);
    }
}