package SubscribeAndNotify;

public class SecondUser implements SubscriberObserver{

    @Override
    public void update(String newData) {
        System.out.println(" this is the new data "+newData);
    }
}
