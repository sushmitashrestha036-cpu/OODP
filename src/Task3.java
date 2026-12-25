public class Task3{
    public static void main(String[] args) {

        BasicPrinter basic = new BasicPrinter();
        basic.print();

        AdvancedPrinter advanced = new AdvancedPrinter();

        advanced.print();
        advanced.scan();
    }
}
interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class BasicPrinter implements Printable {
    public void print() {
        System.out.println("Printing document");
    }
}

class AdvancedPrinter implements Printable, Scannable {

    public void print() {
        System.out.println("Printing document");
    }

    public void scan() {
        System.out.println("Scanning document");
    }
}

