package farm.clase;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Pen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int meters;

    @ManyToOne
    @JoinColumn(name = "farm_id")
    @JsonIgnore
    private Farm farm;

    @OneToMany(mappedBy = "pen", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Horse> horses = new ArrayList<>();
    public Pen() {}
    public Pen(int meters){
        this.meters = meters;
    }
    public int getMeters(){return meters;}
    public void setMeters(int meters){this.meters = meters;}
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
            horse.setPen(this);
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
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Farm getFarm(){return farm;}
    public void setFarm(Farm farm){this.farm = farm;}
}
