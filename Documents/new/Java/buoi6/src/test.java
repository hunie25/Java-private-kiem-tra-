import java.util.ArrayList;
import java.util.List;

public class test {
    public static void main (String[] args){
        List<String> fruits = new ArrayList<>();
        Person personA = new Person();
        Student studentA = new Student("abc", 21, 23535, "HaUi" );
        studentA.eat();
        studentA.graduate(true);

        Person personB = new Student("efg", 19, 2853, "haui");
    }
}
