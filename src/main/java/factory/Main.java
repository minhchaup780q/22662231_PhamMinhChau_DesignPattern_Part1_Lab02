package factory;

public class Main {
    public static void main(String[] args) {
        Logistics logistics;

        logistics  = new SeaFactory();
        logistics.planDelivery();

    }
}