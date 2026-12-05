package mirea.lab5;

public class Task2Demo {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();

        client.setChair(factory.createVictorianChair(150));
        client.sit();

        client.setChair(factory.createMagicChair());
        client.sit();

        client.setChair(factory.createFunctionalChair());
        client.sit();
    }
}