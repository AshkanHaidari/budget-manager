package models;

public class Category {
    private static long idCounter = 1;
    private long id;
    private String name;

    public Category(String name) {
        this.id = idCounter++;
        this.name = name;
    }

    // Constructor for loading from database
    public Category(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "{id: " + id + ", name: " + name + "}";
    }
}
