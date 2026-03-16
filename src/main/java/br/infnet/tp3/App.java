package br.infnet.tp3;
import java.util.*;

public class App {
    public static void main(String[] args) {
        Client client = new Client("João", "joao@email.com");
        Order order = new Order(client);

        order.addItem(new OrderItem("Notebook", 1, 3500.0));
        order.addItem(new OrderItem("Mouse", 2, 80.0));

        // Item 3 da Rubrica: Ocultar delegados.
        // O App não sabe mais como o email é enviado ou a fatura impressa.
        // Ele apenas manda fechar o pedido!
        order.checkout();
    }
}

class Order {
    private Client client;
    private List<OrderItem> items = new ArrayList<>();
    private double discountRate = 0.1;

    public Order(Client client) {
        this.client = client;
    }

    public void addItem(OrderItem item) {
        this.items.add(item);
    }

    // --- ITEM 6: Funções auxiliares para cálculos ---
    private double calculateSubtotal() {
        double subtotal = 0;
        for (OrderItem item : items) {
            subtotal += item.getTotal();
        }
        return subtotal;
    }

    // --- ITEM 4 e 7: Usando a DiscountPolicy (Removendo código morto) ---
    private double calculateDiscountAmount() {
        return DiscountPolicy.calculateDiscount(calculateSubtotal(), discountRate);
    }

    private double calculateFinalTotal() {
        return calculateSubtotal() - calculateDiscountAmount();
    }

    // --- ITEM 6: Função auxiliar para impressão ---
    private void printItems() {
        for (OrderItem item : items) {
            System.out.println(item.getQuantity() + "x " + item.getProductName() + " - R$" + item.getPrice());
        }
    }

    private void printInvoice() {
        System.out.println("Cliente: " + client.getName());
        printItems();
        System.out.println("Subtotal: R$" + calculateSubtotal());
        System.out.println("Desconto: R$" + calculateDiscountAmount());
        System.out.println("Total final: R$" + calculateFinalTotal());
    }

    // --- ITEM 3: Ocultando a dependência do EmailService ---
    private void sendConfirmationEmail() {
        EmailService.sendEmail(client.getEmail(), "Pedido recebido! Obrigado pela compra.");
    }

    // Método principal que orquestra o fechamento do pedido
    public void checkout() {
        printInvoice();
        sendConfirmationEmail();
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