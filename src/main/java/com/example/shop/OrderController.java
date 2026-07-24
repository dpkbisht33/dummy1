package com.example.shop;

/**
 * HTTP-facing boundary for invoice preview requests.
 */
public class OrderController {
  private final OrderService orderService;

  public OrderController(OrderService orderService) {
    this.orderService = orderService;
  }

  /**
   * Simulates GET /invoices/preview?customer=&company=&amount=
   */
  public String previewInvoice(String customerId, String companyName, String amount) {
    InvoiceRequest request = new InvoiceRequest(customerId, companyName, amount);
    return orderService.renderPreview(request);
  }
}
