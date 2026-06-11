package andreasaderi;

import andreasaderi.entities.Category;
import andreasaderi.entities.Customer;
import andreasaderi.entities.Order;
import andreasaderi.entities.Product;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Application {

    public static void main(String[] args) {
        Customer customer1 = new Customer("Andrea", 1);
        Customer customer2 = new Customer("Giorgio", 1);
        Customer customer3 = new Customer("Carmen", 2);
        Customer customer4 = new Customer("Roberto", 2);
        Customer customer5 = new Customer("Antonio", 3);
        Product product1 = new Product("Baby Shampoo", Category.BABY, 5.99);
        Product product2 = new Product("Baby Oil", Category.BABY, 3.99);
        Product product3 = new Product("Baby Talc", Category.BABY, 2.99);
        Product product4 = new Product("Baby Stroller", Category.BABY, 25.99);
        Product product5 = new Product("Baby Shampoo", Category.BABY, 5.99);
        Product product6 = new Product("LOTR", Category.BOOKS, 115.99);
        Product product7 = new Product("Harari", Category.BOOKS, 8.99);
        Product product8 = new Product("Harry Potter", Category.BOOKS, 9.99);
        Product product9 = new Product("Sword", Category.BOYS, 9.99);
        Product product10 = new Product("MiniMoto", Category.BOYS, 99.99);
        Product product11 = new Product("Shield", Category.BOYS, 19.99);
        Order order1 = new Order(new ArrayList<>(List.of(product2, product3, product9)), customer1);
        Order order2 = new Order(new ArrayList<>(List.of(product4, product7, product11)), customer3);
        Order order3 = new Order(new ArrayList<>(List.of(product2, product4, product10)), customer2);
        Order order4 = new Order(new ArrayList<>(List.of(product1, product8, product5)), customer5);
        Order order5 = new Order(new ArrayList<>(List.of(product6)), customer4);
        Order order6 = new Order(new ArrayList<>(List.of(product1)), customer4);
        Order order7 = new Order(new ArrayList<>(List.of(product5)), customer3, LocalDate.of(2021, 3, 1));

//        ES1

        Map<Customer, List<Order>> ordersByCustomer = Order.getListOfOrders().stream().collect(Collectors.groupingBy(Order::getCustomer));


        System.out.println("\nListe di Ordini divise per Customer: \n");
        ordersByCustomer.forEach((customer, orders) -> System.out.println("\nCustomer:\n" + customer + "\n\nOrders: " + orders));
//       ES2


        Map<Customer, Double> customersAndTotals = Order.getListOfOrders().stream().collect(Collectors.groupingBy(Order::getCustomer, Collectors.summingDouble(Order::calculateTotal)));

        System.out.println("\nEcco la lista di clienti e totali:\n");
        customersAndTotals.forEach((customer, totale) -> System.out.println(customer + ": " + totale));
//        ES3
        List<Product> expensiveProducts = Product.getListOfProducts().stream().sorted(Comparator.comparing(Product::getPrice).reversed()).limit(3).toList();

        System.out.println("\nLista dei 3 prodotti più costosi:\n");
        expensiveProducts.forEach(System.out::println);

//        ES4

        OptionalDouble averageTotal = Order.getListOfOrders().stream().mapToDouble(Order::calculateTotal).average();

        if (averageTotal.isPresent())
            System.out.println("\nLa media dei totali degli ordini è: " + averageTotal.getAsDouble());
        else System.out.println("\nNessuna media trovata.");

//        ES5

        Map<Category, Double> categoriesAndTotals = Product.getListOfProducts().stream().collect(Collectors.groupingBy(Product::getCategory, Collectors.summingDouble(Product::getPrice)));

        System.out.println("\nTotali per categoria: ");
        categoriesAndTotals.forEach((category, total) -> System.out.println("Categoria: " + category + " - Totale: " + total));
    }


}
