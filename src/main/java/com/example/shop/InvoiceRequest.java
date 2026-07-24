package com.example.shop;

public record InvoiceRequest(
    String customerId, String companyName, String amount, String notes) {}
