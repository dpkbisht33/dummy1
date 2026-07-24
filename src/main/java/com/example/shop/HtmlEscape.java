package com.example.shop;

/**
 * Minimal HTML escaping for text content inserted into markup.
 */
public final class HtmlEscape {
  private HtmlEscape() {}

  public static String escape(String value) {
    if (value == null) {
      return "";
    }
    return value
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")
        .replace("'", "&#39;");
  }
}
