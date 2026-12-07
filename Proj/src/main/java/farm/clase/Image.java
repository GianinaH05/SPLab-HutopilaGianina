package farm.clase;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.awt.*;
import java.util.concurrent.TimeUnit;

@Entity
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String url;
    public Image(){}
    public Image(String url){
        this.url = url;
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public void print() {
        System.out.println("  Imagina: "+url);
    }
    public String url() {
        return url;
    }
    public Dimension dim() {
        return null;
    }
    public Image content() {
        return this;
    }
    public void accept(Visitor vis){
        vis.visit(this);
    }
    public String getUrl(){return url;}
    public void setUrl(String url){this.url = url;}
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
}
