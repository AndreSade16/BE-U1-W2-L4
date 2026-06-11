package andreasaderi.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static List<Order> listOfOrders = new ArrayList<>();
    private static long numOfOrders = 0;
    private Long id;
    private String status;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private List<Product> products;
    private Customer customer;

    public Order(List<Product> products, Customer customer) {
        this.id = ++numOfOrders;
        this.status = "received";
        this.orderDate = LocalDate.now();
        this.deliveryDate = orderDate.plusDays(3);
        this.products = products;
        this.customer = customer;
        addOrder();
    }

    public Order(List<Product> products, Customer customer, LocalDate date) {
        this.id = ++numOfOrders;
        this.status = "received";
        this.orderDate = date;
        this.deliveryDate = date.plusDays(3);
        this.products = products;
        this.customer = customer;
        addOrder();
    }

    public static long getNumOfOrders() {
        return numOfOrders;
    }

    public static List<Order> getListOfOrders() {
        return listOfOrders;
    }

    public double calculateTotal() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    public void addOrder() {
        listOfOrders.add(this);
    }

    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public List<Product> getProducts() {
        return products;
    }

    public Customer getCustomer() {
        return customer;
    }

    @Override
    public String toString() {
        return "\nOrder{" +
                "id=" + id +
                ", status='" + status + '\'' +
                ", orderDate=" + orderDate +
                ", deliveryDate=" + deliveryDate +
                ", products=" + products +
                ", customer=" + customer +
                '}';
    }
}
