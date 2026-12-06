package farm.clase;

import java.awt.*;
import java.util.concurrent.TimeUnit;

public class Image {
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
}
