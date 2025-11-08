interface Visitor {
    void visit(CPU cpu);
    void visit(GPU gpu);
    void visit(Keyboard kb);
    void visit(Monitor m);
}
