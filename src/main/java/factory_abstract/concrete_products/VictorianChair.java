package factory_abstract.concrete_products;

import factory_abstract.abstract_products.Chair;

public class VictorianChair implements Chair {
    @Override
    public void sitOn() {
        System.out.println("Siting on a victorian chair.");
    }

    @Override
    public boolean hasLeg() {
        return true;
    }
}
