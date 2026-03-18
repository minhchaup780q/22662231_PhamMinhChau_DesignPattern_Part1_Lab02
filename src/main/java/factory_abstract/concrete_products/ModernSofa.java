package factory_abstract.concrete_products;

import factory_abstract.abstract_products.Sofa;

public class ModernSofa implements Sofa {
    @Override
    public void lieOn() {
        System.out.println("Lie on modern sofa.");
    }

    @Override
    public boolean isComfortatble() {
        return true;
    }
}
