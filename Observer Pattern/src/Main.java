import Observer.Mail;
import Observer.Phone;
import Observer.WeatherPlace;

void main() {

    Mail mail= new Mail();
    Phone phone= new Phone();
    WeatherPlace weatherPlace=new WeatherPlace();

    weatherPlace.add(mail);

    weatherPlace.add(phone);

    weatherPlace.notify(20);

}


