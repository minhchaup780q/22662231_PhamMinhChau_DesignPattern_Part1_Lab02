package factory_abstract;

import factory_abstract.abstract_factory.FurnitureFactory;
import factory_abstract.abstract_products.Chair;
import factory_abstract.abstract_products.CoffeeTable;
import factory_abstract.abstract_products.Sofa;

public class InteriorDesigner {
    private Chair chair;
    private Sofa sofa;
    private CoffeeTable table;

    public InteriorDesigner(FurnitureFactory factory) {
        this.chair = factory.createChair();
        this.sofa = factory.createSofa();
        this.table = factory.createCoffeeTable();
    }

    public void decorate(){
        System.out.println("Decorating room with:");
        chair.sitOn();
        sofa.lieOn();
        table.putCoffee();
    }
}
