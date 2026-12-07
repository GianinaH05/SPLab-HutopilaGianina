package farm.clase;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Farm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @OneToMany(mappedBy = "farm", cascade = CascadeType.ALL, orphanRemoval = true)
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
            pen.setFarm(this);
        }
    }
    public void accept(Visitor vis){
        vis.visit(this);
        for(Pen i : pens){
            i.accept(vis);
        }
    }
    public String getName(){return name;}
    public void setName(String name){this.name = name;}
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
}
