package andreasaderi.entities;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private static List<Customer> listOfCustomers = new ArrayList<>();
    private static long numOfCustomers = 0;
    private Long id;
    private String name;
    private int tier;

    public Customer(String name, int tier) {
        this.id = ++numOfCustomers;
        this.name = name;
        this.tier = tier;
        addCustomer();
    }

    public static List<Customer> getListOfCustomers() {
        return listOfCustomers;
    }

    public void addCustomer() {
        listOfCustomers.add(this);
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTier() {
        return tier;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", tier=" + tier +
                '}';
    }
}
