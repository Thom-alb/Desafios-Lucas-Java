import java.time.LocalDate;

public record Pedido(
    String id,
    String cliente,
    String categoria,
    double valor,
    boolean pago,
    LocalDate data
) {}
