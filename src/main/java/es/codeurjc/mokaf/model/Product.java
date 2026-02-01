package es.codeurjc.mokaf.model;

public class Product {

    private String name;
    private String description;
    private String price;
    private String image;
    private String category;
    private int stock;//por si añadimos un stock de cada producto por tienda

    //Used by JPA
    public Product(){

    }

    // Constructor
    public Product(String name, String description, String price, String image, String category, int stock) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.image = image;
        this.category = category;
    }

    // Getters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getPrice() { return price; }
    public String getImage() { return image; }
    public String getCategory() { return category; }
    public int getStock() { return stock; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(String price) { this.price = price; }
    public void setImage(String image) { this.image = image; }
    public void setCategory(String category) { this.category = category; }
    public void setStock(int stock) { this.stock = stock; }

    // ToString para mejor depuración
    @Override
    public String toString() {
        return "MenuItem{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price='" + price + '\'' +
                ", category='" + category + '\'' +
                ", stock=" + stock +
                '}';
    }
}