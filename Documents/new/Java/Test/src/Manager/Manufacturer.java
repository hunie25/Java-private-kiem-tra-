package Manager;

public class Manufacturer {

    private String iD;
    private String name;
    private String address;
    private String emaail;


    public Manufacturer(String emaail, String address, String name, String iD) {
        this.emaail = emaail;
        this.address = address;
        this.name = name;
        this.iD = iD;
    }

    public Manufacturer() {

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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmaail() {
        return emaail;
    }

    public void setEmaail(String emaail) {
        this.emaail = emaail;
    }
}
