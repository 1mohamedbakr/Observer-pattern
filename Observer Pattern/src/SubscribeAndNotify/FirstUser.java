package SubscribeAndNotify;

public class FirstUser implements SubscriberObserver{

    @Override
    public void update(String newData) {
        System.out.println(" this is the new data "+newData);
    }
}
