package OOPs;

//Mobile Application task
class Mobile {
    String brand;
    String model;
    double price;
    int batteryPercentage;
    boolean is5G;

    void makeCall() {
        System.out.println("Making a call");
    }

    void sendMessage() {
        System.out.println("Sending a message");
    }

    void playMusic() {
        System.out.println("Playing music");
    }

    void chargeMobile() {
        batteryPercentage = batteryPercentage + 10;
        System.out.println("Updatedy battery percentage: " + batteryPercentage);
    }

    void displayDetails() {
        System.out.println("Mobile Brand is: " + brand);
        System.out.println("Mobile Model is: " + model);
        System.out.println("Mobile price is: " + price);
        System.out.println("Mobile percentage is: " + batteryPercentage);
        System.out.println("Mobile is5G: " + is5G);
    }

}

public class MobileApp {
    public static void main(String[] args) {
        Mobile m = new Mobile();
        m.brand = "Redmi";
        m.model = "Note 9 pro";
        m.price = 15000.00;
        m.batteryPercentage = 80;
        m.is5G = true;

        m.makeCall();
        m.sendMessage();
        m.playMusic();
        m.chargeMobile();
        m.displayDetails();
    }
}
