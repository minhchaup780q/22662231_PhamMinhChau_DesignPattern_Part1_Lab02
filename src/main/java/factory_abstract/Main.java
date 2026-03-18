package factory_abstract;
import factory_abstract.abstract_factory.FurnitureFactory;
import factory_abstract.concrete_factories.VictorianFurnitureFactory;

public class Main {
    public static void main(String[] args) {

        // Khách hàng chọn phong cách Cổ điển
        FurnitureFactory factory = new VictorianFurnitureFactory();

        InteriorDesigner room = new InteriorDesigner(factory);
        room.decorate();

    }
}
