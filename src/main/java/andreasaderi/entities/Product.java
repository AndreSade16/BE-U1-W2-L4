package andreasaderi.entities;

import java.util.ArrayList;
import java.util.List;

public class Product {
    private static List<Product> listOfProducts = new ArrayList<>();
    private static long numOfProducts = 0;
    private Long id;
    private String name;
    private Category category;
    private double price;

    public Product(String name, Category category, double price) {
        this.id = ++numOfProducts;
        this.name = name;
        this.category = category;
        this.price = price;
        addProduct();
    }

    public static List<Product> getListOfProducts() {
        return listOfProducts;
    }

    public static long getNumOfProducts() {
        return numOfProducts;
    }

    public void addProduct() {
        listOfProducts.add(this);
    }


//    GETTERS

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category=" + category +
                ", price=" + price +
                '}';
    }
}
