package factory_abstract.abstract_factory;

import factory_abstract.abstract_products.Chair;
import factory_abstract.abstract_products.CoffeeTable;
import factory_abstract.abstract_products.Sofa;

public interface FurnitureFactory {
    Chair createChair();
    Sofa createSofa();
    CoffeeTable createCoffeeTable();
}
