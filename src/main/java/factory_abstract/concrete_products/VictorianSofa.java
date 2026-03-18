package factory_abstract.concrete_products;

import factory_abstract.abstract_products.Sofa;

public class VictorianSofa implements Sofa {


    @Override
    public void lieOn() {
        System.out.println("Lie on victorian sofa.");
    }

    @Override
    public boolean isComfortatble() {
        return true;
    }
}
