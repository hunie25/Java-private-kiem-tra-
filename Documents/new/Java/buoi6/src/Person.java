public class Person {

    private String name;
    private int age;
    private String Gender;
    private static final double PI = 3.14;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Person(){

    }

    public void eat(){
        System.out.println("toi dang an");
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
