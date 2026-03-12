package factory;

public class Ship implements Transport {

    public Ship() {
    }

    @Override
    public void delivery() {
        System.out.println("Delivery by ship");
    }
}
