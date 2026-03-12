package factory;

import factory.Transport;

public class Truck implements Transport {

    public Truck() {
    }

    @Override
    public void delivery() {
        System.out.println("Delivery by truck");
    }
}
