package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class OrderControllerTest {

  @Test
  void previewInvoice_rendersCompanyNameAndNotes() {
    OrderController controller = new OrderController(new OrderService(new InvoiceRenderer()));

    String html = controller.previewInvoice("u-1", "Acme Corp", "10.00", "Pay by Friday");

    assertTrue(html.contains("Invoice for Acme Corp"));
    assertTrue(html.contains("Customer: u-1"));
    assertTrue(html.contains("Amount: $10.00"));
    assertTrue(html.contains("Pay by Friday"));
  }

  @Test
  void previewInvoice_escapesCompanyNameHtml() {
    OrderController controller = new OrderController(new OrderService(new InvoiceRenderer()));

    String html =
        controller.previewInvoice(
            "u-1", "Evil <script>alert(1)</script>", "10.00", "safe note");

    assertFalse(html.contains("<script>alert(1)</script>"));
    assertTrue(html.contains("Evil &lt;script&gt;alert(1)&lt;/script&gt;"));
  }
}
