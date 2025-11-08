class GPU implements Part {
    double price;
    String name;
    GPU(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public void accept(Visitor v) {
        v.visit(this);
    }
}
