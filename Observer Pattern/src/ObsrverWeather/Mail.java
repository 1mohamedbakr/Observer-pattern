package ObsrverWeather;

public class Mail implements Observer {

    @Override
    public void update(float weather) {

        System.out.println("Mail "+weather);

    }
}
