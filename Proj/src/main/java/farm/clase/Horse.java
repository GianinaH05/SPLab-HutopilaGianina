package farm.clase;

public class Horse {
    private String name;
    private String breed;
    private String photo; // path or URL to the image
    private int age;
    private String sport;

    public Horse() {}

    public Horse(String name, String breed, String photo, int age, String sport) {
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
        System.out.println("  Photo: " + photo);
    }
}
