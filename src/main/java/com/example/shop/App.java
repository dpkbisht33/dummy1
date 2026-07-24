package com.example.shop;

/**
 * Local entrypoint for a quick smoke run.
 */
public final class App {
  public static void main(String[] args) {
    OrderController controller = new OrderController(new OrderService(new InvoiceRenderer()));

    String html = controller.previewInvoice("alice", "Acme Corp", "42.50");
    System.out.println(html);
  }
}
