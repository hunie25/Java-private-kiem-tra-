package Manager;

public class FoodProduct extends Product {
    @Override
    public double getDiscountPrice () {

        return price * 0.05 ;
    }

}
