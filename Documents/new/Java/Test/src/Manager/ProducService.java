package Manager;

public interface ProducService {

    void addProduct (Product p);
    void updateProduct (String iD, Product newInFo);
    Product findByName (String name);
    void sortByPriceAcs();
    void sortByPriceDesc();
    void priceProducts();

}
