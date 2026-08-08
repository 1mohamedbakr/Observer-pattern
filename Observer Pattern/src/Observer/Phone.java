package Observer;

public class Phone  implements Observer {
    @Override
    public void update(float weather) {

        System.out.println("Phone "+weather);

    }
}
