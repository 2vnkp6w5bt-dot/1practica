package mirea.lab5;

public class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Магический стул показывает фокус");
    }

    @Override
    public String getName() {
        return "Магический стул";
    }
}