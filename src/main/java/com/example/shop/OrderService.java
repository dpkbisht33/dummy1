package com.example.shop;

/**
 * Builds invoice preview view models and delegates rendering.
 */
public class OrderService {
  private final InvoiceRenderer renderer;

  public OrderService(InvoiceRenderer renderer) {
    this.renderer = renderer;
  }

  public String renderPreview(InvoiceRequest request) {
    String displayName =
        request.companyName() == null || request.companyName().isBlank()
            ? "Unknown"
            : request.companyName().trim();

    InvoiceViewModel viewModel =
        new InvoiceViewModel(request.customerId(), displayName, request.amount());
    return renderer.toHtml(viewModel);
  }
}
