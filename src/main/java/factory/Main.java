package factory;

import factory.Logistics;
import factory.SeaLogistics;

public class Main {
    public static void main(String[] args) {
        Logistics logistics;

        logistics = new SeaLogistics();
        logistics.planDelivery();
    }
}