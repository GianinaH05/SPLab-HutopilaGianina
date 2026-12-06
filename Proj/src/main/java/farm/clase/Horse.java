package farm.clase;

public class Horse {
    private String name;
    private String breed;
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
        photo.print();
    }
    public int getAge(){return age;}
    public void accept(Visitor vis){
        vis.visit(this);
    }
}
