package farm.clase;

import java.util.ArrayList;
import java.util.List;

public class Farm {
    private String name;
    private List<Pen> pens = new ArrayList<>();
    public Farm(){}
    public Farm(String name){
        this.name = name;
    }
    public void print(){
        System.out.println("Ferma: " + name);
        System.out.println("Tarcurile:");
        for(Pen i : pens){
           i.print();
        }
    }
    public List<Pen> getPens(){return pens;}
    public void addPen(Pen pen){
        if(pen != null) {
            pens.add(pen);
        }
    }
    public void accept(Visitor vis){
        vis.visit(this);
        for(Pen i : pens){
            i.accept(vis);
        }
    }
}
