// ABSTRACTION
abstract class Phone {

    // ENCAPSULATION
    private String brand;

    public Phone(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public abstract void makeCall(String number);
}

// INHERITANCE - Child Class 1
class SmartPhone extends Phone {

    private int batteryLevel;

    public SmartPhone(String brand, int batteryLevel) {
        super(brand);
        this.batteryLevel = batteryLevel;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void makeCall(String number) {
        System.out.println(getBrand() +
                " Smartphone is making a video call to " + number);
        batteryLevel -= 5;
    }

    public void browseInternet() {
        System.out.println(getBrand() +
                " Smartphone is browsing the internet.");
    }
}

// INHERITANCE - Child Class 2
class BasicPhone extends Phone {

    public BasicPhone(String brand) {
        super(brand);
    }

    @Override
    public void makeCall(String number) {
        System.out.println(getBrand() +
                " Basic Phone is making a voice call to " + number);
    }

    public void sendSMS(String number) {
        System.out.println(getBrand() +
                " Basic Phone is sending SMS to " + number);
    }
}

// MAIN CLASS
public class Main {

    public static void main(String[] args) {

        Phone smartPhone = new SmartPhone("Samsung", 100);
        Phone basicPhone = new BasicPhone("Nokia");

        // POLYMORPHISM
        smartPhone.makeCall("+255712000000");
        basicPhone.makeCall("+255754111111");

        System.out.println();

        ((SmartPhone) smartPhone).browseInternet();
        ((BasicPhone) basicPhone).sendSMS("+255754111111");

        System.out.println();

        System.out.println("Smartphone Brand: " +
                smartPhone.getBrand());

        System.out.println("Basic Phone Brand: " +
                basicPhone.getBrand());
    }
}