package factory_abstract.concrete_products;

import factory_abstract.abstract_products.Chair;

public class ModernChair implements Chair {
    @Override
    public void sitOn() {
        System.out.println("Siting on a modern chair.");
    }

    @Override
    public boolean hasLeg() {
        return true;
    }
}
