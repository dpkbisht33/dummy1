package com.example.shop;

/**
 * Renders an invoice preview as HTML.
 */
public class InvoiceRenderer {

  public String toHtml(InvoiceViewModel model) {
    return """
        <!DOCTYPE html>
        <html>
          <head><title>Invoice Preview</title></head>
          <body>
            <h1>Invoice for %s</h1>
            <p>Customer: %s</p>
            <p>Amount: $%s</p>
            <section class="notes">%s</section>
          </body>
        </html>
        """
        .formatted(
            HtmlEscape.escape(model.companyDisplayName()),
            HtmlEscape.escape(model.customerId()),
            HtmlEscape.escape(model.amount()),
            // Notes are sanitized in OrderService before they reach the renderer.
            model.notes());
  }
}
