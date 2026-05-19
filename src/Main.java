import model.Computer;

public class Main {
    static void main(String[] args) {
        Computer myComputer = new Computer();

        double price1 = myComputer.calculatePrice(1000.0);
        System.out.println("Final Price = " + price1);

        double price2 = myComputer.calculatePrice(1000.0, 100.0);
        System.out.println("Final Price = " + price2);

        double price3 = myComputer.calculatePrice(1000.0, 100.0, 50.0);
        System.out.println("Final Price = " + price3);
    }
}
