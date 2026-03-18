package factory_abstract.concrete_products;

import factory_abstract.abstract_products.CoffeeTable;

public class VictorianCoffeeTable implements CoffeeTable {


    @Override
    public void putCoffee() {
        System.out.println("Put coffee on victorian table.");
    }

    @Override
    public String getSize() {
        return "small";
    }
}
