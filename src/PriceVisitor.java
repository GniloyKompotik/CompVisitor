class PriceVisitor implements Visitor {
    double total = 0;
    public void visit(CPU cpu) { total += cpu.price; }
    public void visit(GPU gpu) { total += gpu.price; }
    public void visit(Keyboard kb) { total += kb.price; }
    public void visit(Monitor m) { total += m.price; }
}
