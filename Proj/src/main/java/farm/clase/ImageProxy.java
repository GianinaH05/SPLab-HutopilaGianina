package farm.clase;

import java.awt.*;

public class ImageProxy {
    private String url;
    private Dimension dim;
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
}
