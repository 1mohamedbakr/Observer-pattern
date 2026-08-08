import ObsrverWeather.Mail;
import ObsrverWeather.Phone;
import ObsrverWeather.WeatherPlace;
import SubscribeAndNotify.FirstUser;
import SubscribeAndNotify.SecondUser;
import SubscribeAndNotify.SubscriberObserver;
import SubscribeAndNotify.YouTubeChannel;

public class Main {
//    public static void main(String[] args) {
//        Phone phone = new Phone();
//        Mail mail= new Mail();
//
//        WeatherPlace weatherPlace= new WeatherPlace();
//        weatherPlace.add(phone);
//        weatherPlace.add(mail);
//
//        weatherPlace.notify(10);
//
//    }
public static void main(String[] args) {
    FirstUser firstUser = new FirstUser();
    SecondUser secondUser= new SecondUser();

    YouTubeChannel youTubeChannel= new YouTubeChannel();
    youTubeChannel.add(firstUser);
    youTubeChannel.add(secondUser);

    youTubeChannel.notify("10");

}
}