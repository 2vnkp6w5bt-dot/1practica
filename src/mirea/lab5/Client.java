package mirea.lab5;

public class Client {
    private Chair chair;

    public void sit() {
        if (chair == null) {
            System.out.println("Стула нет, сидеть не на чем");
            return;
        }
        System.out.println("Клиент сидит на: " + chair.getName());
    }

    public void setChair(Chair chair) {
        this.chair = chair;
    }
}