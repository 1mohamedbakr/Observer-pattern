public class Car implements Vehicle{
    @Override
    public void push() {
        System.out.println("The car is push");
    }

    @Override
    public void stop() {
        System.out.println("The car is stopped");
    }

    @Override
    public void horn() {
        System.out.println("The car is horn");
    }
}
