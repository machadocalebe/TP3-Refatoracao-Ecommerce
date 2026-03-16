package br.infnet.tp3;

import java.util.*;

public class App {
    public static void main(String[] args) {
        // Agora instanciamos o Cliente primeiro
        Client client = new Client("João", "joao@email.com");

        // Passamos o cliente para o Pedido
        Order order = new Order(client);

        // Adicionamos os objetos fechados, sem mexer em 3 listas diferentes!
        order.addItem(new OrderItem("Notebook", 1, 3500.0));
        order.addItem(new OrderItem("Mouse", 2, 80.0));

        order.printInvoice();
        order.sendEmail();
    }
}

class Order {
    // Atributos agora são privados (Encapsulamento - Item 1)
    private Client client;
    private List<OrderItem> items = new ArrayList<>();
    private double discountRate = 0.1;

    // Construtor exige um cliente
    public Order(Client client) {
        this.client = client;
    }

    // Método seguro para adicionar itens na lista
    public void addItem(OrderItem item) {
        this.items.add(item);
    }

    public void printInvoice() {
        double total = 0;
        System.out.println("Cliente: " + client.getName());

        // O loop agora percorre os objetos OrderItem em vez de índices numéricos
        for (OrderItem item : items) {
            System.out.println(item.getQuantity() + "x " + item.getProductName() + " - R$" + item.getPrice());
            total += item.getTotal(); // Usamos o método getTotal() que criamos no OrderItem!
        }

        System.out.println("Subtotal: R$" + total);
        System.out.println("Desconto: R$" + (total * discountRate));
        System.out.println("Total final: R$" + (total * (1 - discountRate)));
    }

    public void sendEmail() {
        EmailService.sendEmail(client.getEmail(), "Pedido recebido! Obrigado pela compra.");
    }
}

class EmailService {
    public static void sendEmail(String to, String message) {
        System.out.println("Enviando e-mail para " + to + ": " + message);
    }
}

class DiscountPolicy {
    public static double calculateDiscount(double amount, double rate) {
        return amount * rate;
    }
}

class Client {
    private String name;
    private String email;

    public Client(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
}

class OrderItem {
    private String productName;
    private int quantity;
    private double price;

    public OrderItem(String productName, int quantity, double price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    // Já resolvemos uma lógica aqui: a própria linha do item sabe calcular seu total!
    public double getTotal() {
        return price * quantity;
    }
}