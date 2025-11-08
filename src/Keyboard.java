class Keyboard implements Part {
    double price;
    Keyboard(double price) {
        this.price = price;
    }
    public void accept(Visitor v) {
        v.visit(this);
    }
}
