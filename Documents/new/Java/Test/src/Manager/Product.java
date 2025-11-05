package Manager;

public class  Product {

    private String iD;
    private String name;
    private double price;
    private int quantity;
    private String category;
    private Manufacturer manufacturer;


    public Product(String iD, String name, double price, int quantity, String category, Manufacturer manufacturer) {
        this.iD = iD;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
        this.manufacturer = manufacturer;
    }

    public Product (){

    }

    public String getiD() {
        return iD;
    }

    public void setiD(String iD) {
        this.iD = iD;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

    public double getDiscountPrice () {
        return price;
    }


    @Override
    public String toString() {
        return "Product{" +
                "iD='" + iD + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", category='" + category + '\'' +
                ", manufacturer=" + manufacturer +
                '}';
    }

}
