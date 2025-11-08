public class Computer {
    Part[] parts;
    Computer() {
        parts = new Part[] {
                new CPU("Intel i5 10400f", 51860),
                new GPU("RTX 4060 8gb", 209990),
                new Keyboard(20000),
                new Monitor(80000)
        };
    }
    void accept(Visitor v) {
        for (Part p : parts) p.accept(v);
    }
    public static void main(String[] args) {
        Computer c = new Computer();
        InfoVisitor info = new InfoVisitor();
        PriceVisitor price = new PriceVisitor();

        c.accept(info);
        c.accept(price);

        System.out.println("Total price: ₸" + price.total);
    }
}
