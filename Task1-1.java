public class Main {
    public static void main(String[] args) {
        Phone p1 = new Phone();
        p1.setBrand("Xiaomi"); p1.setModel("Redmi Note 13"); p1.setPrice(24999);
        
        Phone p2 = new Phone("Apple", "iPhone 15", 89999);
        
        System.out.println("Телефон 1: " + p1.getBrand() + " " + p1.getModel() + ", Цена: " + p1.getPrice());
        System.out.println("Телефон 2: " + p2.getBrand() + " " + p2.getModel() + ", Цена: " + p2.getPrice());
    }
}
class Phone {
    private String brand, model; private double price;
    public Phone() {}
    public Phone(String b, String m, double p) { brand = b; model = m; price = p; }
    public String getBrand() { return brand; } public void setBrand(String b) { brand = b; }
    public String getModel() { return model; } public void setModel(String m) { model = m; }
    public double getPrice() { return price; } public void setPrice(double p) { price = p; }
}