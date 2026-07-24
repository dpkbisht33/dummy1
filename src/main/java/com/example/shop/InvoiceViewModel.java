package com.example.shop;

public record InvoiceViewModel(
    String customerId, String companyDisplayName, String amount, String notes) {}
