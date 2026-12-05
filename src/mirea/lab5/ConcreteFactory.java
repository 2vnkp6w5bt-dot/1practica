package mirea.lab5;

public class ConcreteFactory implements ComplexAbstractFactory {
    @Override
    public Complex createComplex() {
        return new ConcreteComplex();
    }

    @Override
    public Complex createComplex(int real, int image) {
        return new ConcreteComplex(real, image);
    }
}