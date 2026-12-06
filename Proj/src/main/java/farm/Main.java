package farm;

import farm.clase.*;

public class Main {
    public static void main(String[] args){
        Horse h1 = new Horse("Fulger", "Arabian", new ImageProxy("fulger.jpg"), 6, "Racing");
        Horse h2 = new Horse("Murgu", "Friesian", new ImageProxy("murgu.jpg"), 9, "Dressage");
        Horse h3 = new Horse("Steluta", "Hanoverian", new ImageProxy("steluta.jpg"), 5, "Show Jumping");

        Pen pen1 = new Pen(150);
        pen1.addHorse(h1);
        pen1.addHorse(h2);

        Pen pen2 = new Pen(200);
        pen2.addHorse(h3);

        Pen emptyPen = new Pen(100);
        Farm farm = new Farm("StarShine");
        farm.addPen(pen1);
        farm.addPen(pen2);
        farm.addPen(emptyPen);
        farm.print();
        FarmStatistics visitor = new FarmStatistics();
        farm.accept(visitor);
        visitor.printStatistics();
    }
}
