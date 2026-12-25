public class Task7 {

    public static void main(String[] args) {

        RealDuck real = new RealDuck();

        real.swim();
        real.quack();

        WoodenDuck wooden = new WoodenDuck();

        wooden.swim();
    }
}
interface Quackable {
    void quack();
}

class Duck {

    public void swim() {
        System.out.println("Swimming");
    }
}

class RealDuck extends Duck implements Quackable {

    public void quack() {
        System.out.println("Quacking");
    }
}

class WoodenDuck extends Duck {

    // WoodenDuck does not implement Quackable

}

