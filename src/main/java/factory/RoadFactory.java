package factory;

public class RoadFactory extends Logistics{
    @Override
    public Transport createTransport() {
        return new Truck();
    }
}
