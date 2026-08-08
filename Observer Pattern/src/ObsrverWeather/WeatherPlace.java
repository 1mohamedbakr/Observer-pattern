package ObsrverWeather;

import java.util.ArrayList;
import java.util.List;

public class WeatherPlace {
    List<Observer> observerList = new ArrayList<>();

    public void add(Observer observer) {
        observerList.add(observer);
    }

    public void remove(Observer observer) {
        observerList.remove(observer);
    }

    public void notify(float weather){
        for (Observer observer:observerList){
            observer.update(weather);

        }
    }
}
