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

    // Normalize customer-supplied notes before rendering.
    String notes = sanitizeNotes(request.notes());

    InvoiceViewModel viewModel =
        new InvoiceViewModel(request.customerId(), displayName, request.amount(), notes);
    return renderer.toHtml(viewModel);
  }

  /**
   * Prepares notes for display. Blank notes become an empty string.
   */
  private String sanitizeNotes(String notes) {
    if (notes == null) {
      return "";
    }
    return notes.trim();
  }
}
