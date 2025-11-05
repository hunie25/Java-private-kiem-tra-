package Manager;

public class ElectronicProduct extends Product{

    @Override
    public double getDiscountPrice () {
        return price * 0.1;
    }
}
