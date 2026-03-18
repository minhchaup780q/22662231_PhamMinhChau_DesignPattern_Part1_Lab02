package factory_abstract.concrete_factories;

import factory_abstract.abstract_factory.FurnitureFactory;
import factory_abstract.abstract_products.Chair;
import factory_abstract.abstract_products.CoffeeTable;
import factory_abstract.abstract_products.Sofa;
import factory_abstract.concrete_products.ModernChair;
import factory_abstract.concrete_products.ModernCoffeeTable;
import factory_abstract.concrete_products.ModernSofa;

public class ModernFurnitureFactory implements FurnitureFactory {
    @Override
    public Chair createChair() {
        return new ModernChair();
    }

    @Override
    public Sofa createSofa() {
        return new ModernSofa();
    }

    @Override
    public CoffeeTable createCoffeeTable() {
        return new ModernCoffeeTable();
    }
}
