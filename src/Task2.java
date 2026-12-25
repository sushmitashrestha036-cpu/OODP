public class Task2 {
    public static void main(String[] args) {

        Discount regular = new RegularDiscount();
        Discount vip = new VIPDiscount();

        System.out.println(regular.calculateDiscount(1000));
        System.out.println(vip.calculateDiscount(1000));
    }
}
interface Discount {
    double calculateDiscount(double amount);
}

class RegularDiscount implements Discount {
    public double calculateDiscount(double amount) {
        return amount * 0.10;
    }
}

class VIPDiscount implements Discount {
    public double calculateDiscount(double amount) {
        return amount * 0.20;
    }
}

