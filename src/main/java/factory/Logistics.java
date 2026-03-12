package factory;

public abstract class Logistics {

    // Đây chính là Factory Method
    public abstract Transport createTransport();
    public void planDelivery() {
        Transport t = createTransport();
        t.delivery();
    }


}
