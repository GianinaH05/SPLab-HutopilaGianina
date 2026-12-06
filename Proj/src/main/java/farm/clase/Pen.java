package farm.clase;

import java.util.ArrayList;
import java.util.List;

public class Pen {
    private int meters;
    private List<Horse> horses = new ArrayList<>();
    public Pen() {}
    public Pen(int meters){
        this.meters = meters;
    }
    public int getMeters(){return meters;}
    public void print(){
        System.out.println("Dimensiune tarc " + meters + " m^2");
        System.out.println("Cai:");
        if(horses == null || horses.isEmpty()){
            System.out.println("In acest tarc nu exista cai");
        }
        else {
            for(Horse i: horses){
                i.print();
            }
        }
    }
    public void addHorse(Horse horse){
        if(horse != null){
            horses.add(horse);
        }
    }
    public List<Horse> getHorses(){return horses;}
    public void accept(Visitor vis){
        vis.visit(this);
        for(Horse i : horses){
            i.accept(vis);
        }
    }
}
