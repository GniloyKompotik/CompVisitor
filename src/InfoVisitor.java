class InfoVisitor implements Visitor {
    public void visit(CPU cpu) { System.out.println("CPU: " + cpu.name + " ₸" + cpu.price); }
    public void visit(GPU gpu) { System.out.println("GPU: " + gpu.name + " ₸" + gpu.price); }
    public void visit(Keyboard kb) { System.out.println("Keyboard ₸" + kb.price); }
    public void visit(Monitor m) { System.out.println("Monitor ₸" + m.price); }
}
