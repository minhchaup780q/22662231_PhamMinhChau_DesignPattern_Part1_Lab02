package factory_abstract.concrete_factories;

import factory_abstract.abstract_factory.FurnitureFactory;
import factory_abstract.abstract_products.Chair;
import factory_abstract.abstract_products.CoffeeTable;
import factory_abstract.abstract_products.Sofa;
import factory_abstract.concrete_products.VictorianChair;
import factory_abstract.concrete_products.VictorianCoffeeTable;
import factory_abstract.concrete_products.VictorianSofa;

public class VictorianFurnitureFactory implements FurnitureFactory {
    @Override
    public Chair createChair() {
        return new VictorianChair();
    }

    @Override
    public Sofa createSofa() {
        return new VictorianSofa();
    }

    @Override
    public CoffeeTable createCoffeeTable() {
        return new VictorianCoffeeTable();
    }
}
