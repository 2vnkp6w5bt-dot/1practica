package mirea.lab5;

public class ConcreteComplex implements Complex {
    private int real;
    private int image;

    public ConcreteComplex() {
        this.real = 0;
        this.image = 0;
    }

    public ConcreteComplex(int real, int image) {
        this.real = real;
        this.image = image;
    }

    @Override
    public int getReal() {
        return real;
    }

    @Override
    public int getImage() {
        return image;
    }

    @Override
    public String toString() {
        if (image >= 0) {
            return real + " + " + image + "i";
        }
        return real + " - " + (-image) + "i";
    }
}