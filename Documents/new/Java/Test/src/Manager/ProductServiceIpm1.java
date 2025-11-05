package Manager;

import java.util.ArrayList;

public class ProductServiceIpm1 {

    private ArrayList<Product> products;

        public ProductServiceIpm1(ArrayList<Product> products) {
            this.products = products;
        }

        public ProductServiceIpm1() {
        }

        public ArrayList<Product> getProducts() {
            return products;
        }

        public void setProducts(ArrayList<Product> products) {
            this.products = products;
        }

        

        @Override
        public void sortByScoreDesc() {
            products.sort((s1, s2) -> Double.compare(s2.getPrice(), s1.getPrice()));
            printProduct();
        }

        @Override
        public void sortByScoreAsc() {
            products.sort((s1, s2) -> Double.compare(s1.getPrice(), s2.getPrice()));
            printProduct();
        }

        @Override
        public Product findByName(String name) {
            for (Product p : products) {
                if (p.getName().equals(name)) {
                    return p;
                }
            }
            return null;
        }

        @Override
        public void printProducts() {
            System.out.printf("%-6s | %-20s | %-10s | %-3s | %-10s | %-15s | \n",
                    "ID", "Name", "Catagory", "Manufacturer", "Quantity", "Price", "Discount Price");
            System.out.println("----------------------------------------------------------------------------------------------------------");
            for (Product p : products) {
                System.out.printf("%-6s | %-20s | %-3d | %-25s | %-8s | %-15s \n",
                        p.getiD(), p.getName(), p.getCategory(), p.getManufacturer(), p.getQuantity(), p.getPrice(), p.getDiscountPrice();
            }
        }
    }


