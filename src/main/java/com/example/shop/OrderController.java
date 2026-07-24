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
   * Simulates GET /invoices/preview?customer=&company=&amount=&notes=
   */
  public String previewInvoice(
      String customerId, String companyName, String amount, String notes) {
    InvoiceRequest request = new InvoiceRequest(customerId, companyName, amount, notes);
    return orderService.renderPreview(request);
  }
}
