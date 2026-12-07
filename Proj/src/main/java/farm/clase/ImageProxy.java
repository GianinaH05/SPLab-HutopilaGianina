package farm.clase;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.awt.*;

@Entity
public class ImageProxy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String url;
    @Transient
    private Dimension dim;
    @OneToOne(cascade = CascadeType.ALL)
    @JsonIgnore
    private Image realImage;
    public ImageProxy(){}
    public ImageProxy(String url){
        this.url = url;
    }
    public void print() {
        realImage = loadImage();
        realImage.print();
    }
    public String url() {
        return url;
    }
    public Dimension dim() {
        return dim;
    }
    public Image content() {
        return loadImage();
    }
    public Image loadImage(){
        if(realImage == null){
            realImage = new Image(url);
        }
        return realImage;
    }
    public void accept(Visitor vis){
        vis.visit(this);
    }
    public String getUrl(){return url;}
    public void setUrl(String url){this.url = url;}
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
}
