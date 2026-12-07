package farm.clase;

public class FarmStatistics implements Visitor{
    private int totalPens;
    private int totalArea;
    private int totalHorses;
    private int totalAge;
    public FarmStatistics(){
        totalPens = 0;
        totalArea = 0;
        totalHorses = 0;
        totalAge = 0;
    }
    @Override
    public void visit(Farm farm) {}

    @Override
    public void visit(Pen pen) {
        totalPens++;
        totalArea += pen.getMeters();
    }

    @Override
    public void visit(Horse horse) {
        totalHorses++;
        totalAge += horse.getAge();
    }

    @Override
    public void visit(Image image) {}

    @Override
    public void visit(ImageProxy imageProxy) {}

    public double getAvgAge(){
        if(totalHorses != 0) {
            return (double) totalAge / totalHorses;
        }
        return 0;
    }

    public int getTotalAge() {return totalAge;}
    public int getTotalPens() {return totalPens;}
    public int getTotalHorses() {return totalHorses;}
    public int getTotalArea() {return totalArea;}

    public void printStatistics(){
        System.out.println("Farm statistics:");
        System.out.println("*** Numarul de tarcuri: " + totalPens);
        System.out.println("*** Arie totala: " + totalArea);
        System.out.println("*** Numarul de cai: " + totalHorses);
        System.out.println("*** Varsta media a cailor: " + getAvgAge());
    }
}
