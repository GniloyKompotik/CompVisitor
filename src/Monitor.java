class Monitor implements Part {
    double price;
    Monitor(double price) {
        this.price = price;
    }
    public void accept(Visitor v) {
        v.visit(this);
    }
}
