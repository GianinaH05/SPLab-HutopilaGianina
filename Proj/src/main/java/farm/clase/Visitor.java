package farm.clase;

public interface Visitor {
    void visit(Farm farm);
    void visit(Pen pen);
    void visit(Horse horse);
    void visit(Image image);
    void visit(ImageProxy imageProxy);
}
