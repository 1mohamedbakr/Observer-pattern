package SubscribeAndNotify;

import ObsrverWeather.Observer;

import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel {
//List<>

List<SubscriberObserver> observerList= new ArrayList<>();



    public void add(SubscriberObserver observer) {
        observerList.add(observer);
    }

    public void remove(SubscriberObserver observer) {
        observerList.remove(observer);
    }

    public void notify(String newData) {

        for (SubscriberObserver observer:observerList){
            observer.update(newData);
        }

    }
}
