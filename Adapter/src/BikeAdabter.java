public class BikeAdabter implements Vehicle {
    private Bike bike=new Bike();

    @Override
    public void push() {
        bike.bikeMovement();
    }

    @Override
    public void stop() {
        bike.bikeStop();
    }

    @Override
    public void horn() {
        bike.bikeHorn();
    }
}
