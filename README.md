# crossflow-bug-demo

Clean baseline Java project used as a fixture for an AI GitHub PR review agent.

Flow:

```
OrderController → OrderService → InvoiceRenderer
```

User-controlled fields are HTML-escaped in `InvoiceRenderer` via `HtmlEscape` before being inserted into markup.

## Layout

```
src/main/java/com/example/shop/
  App.java
  OrderController.java
  OrderService.java
  InvoiceRenderer.java
  HtmlEscape.java
  InvoiceRequest.java
  InvoiceViewModel.java
```

## Build / run

```bash
mvn test
mvn -q package
java -jar target/crossflow-bug-demo-0.1.0-SNAPSHOT.jar
```
