package factory_abstract.concrete_products;

import factory_abstract.abstract_products.CoffeeTable;

public class ModernCoffeeTable implements CoffeeTable {


    @Override
    public void putCoffee() {
        System.out.println("Put coffee on modern table.");
    }

    @Override
    public String getSize() {
        return "small";
    }
}
