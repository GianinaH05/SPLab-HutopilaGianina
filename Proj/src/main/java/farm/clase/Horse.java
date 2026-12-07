package farm.clase;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Horse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pen_id")
    @JsonIgnore
    private Pen pen;
    private String name;
    private String breed;
    @OneToOne(cascade = CascadeType.ALL)
    private ImageProxy photo;
    private int age;
    private String sport;

    public Horse() {}

    public Horse(String name, String breed, ImageProxy photo, int age, String sport) {
        this.name = name;
        this.breed = breed;
        this.photo = photo;
        this.age = age;
        this.sport = sport;
    }
    public void print() {
        System.out.println("-- " + name + " --");
        System.out.println("  Rasa: " + breed);
        System.out.println("  Varsta: " + age);
        System.out.println("  Sport: " + sport);
        if(photo != null) {
            photo.print();
        }
    }
    public String getName(){return name;}
    public void setName(String name){this.name = name;}
    public String getBreed(){return breed;}
    public void setBreed(String breed){this.breed = breed;}
    public int getAge(){return age;}
    public void setAge(int age){this.age = age;}
    public String getSport(){return sport;}
    public void setSport(String sport) {this.sport = sport;}
    public ImageProxy getPhoto() {return photo;}
    public void setPhoto(ImageProxy photo) {this.photo = photo;}
    public Pen getPen() {return pen;}
    public void setPen(Pen pen) {this.pen = pen;}
    public void accept(Visitor vis){
        vis.visit(this);
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
}
