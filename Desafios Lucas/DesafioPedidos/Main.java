import java.time.LocalDate;
import java.util.List;

public class Main extends AnalisarPedidos {
    public static void main(String[] args) {
        List<Pedido> pedidos = List.of(
            new Pedido("1", "Ana",    "Eletrônicos",  2500.00, true,  LocalDate.of(2026, 12, 1)),
            new Pedido("2", "Bruno",  "Alimentos",      85.50, true,  LocalDate.of(2026, 12, 2)),
            new Pedido("3", "Ana",    "Eletrônicos",  1200.00, false, LocalDate.of(2026, 12, 3)),
            new Pedido("4", "Carla",  "Roupas",        320.00, true,  LocalDate.of(2026, 12, 4)),
            new Pedido("5", "Bruno",  "Alimentos",     150.00, true,  LocalDate.of(2026, 12, 5)),
            new Pedido("6", "Carla",  "Roupas",        450.00, false, LocalDate.of(2026, 12, 6)),
            new Pedido("7", "Diego",  "Eletrônicos",  3100.00, true,  LocalDate.of(2026, 12, 7)),
            new Pedido("8", "Ana",    "Alimentos",      60.00, true,  LocalDate.of(2026, 12, 8)),
            new Pedido("9", "Diego",  "Livros",         95.00, true,  LocalDate.of(2026, 12, 9)),
            new Pedido("10", "Bruno", "Roupas",        210.00, true,  LocalDate.of(2026, 12, 10))
        );

        System.out.println("Acima de 500:");
        filtrar(pedidos, p -> p.valor() > 500.0).forEach(System.out::println);

        System.out.println("\nApenas pagos:");
        filtrar(pedidos, Pedido::pago).forEach(System.out::println);

        System.out.println("\nTotal por categoria:\n" + totalPorCategoria(pedidos));
        System.out.println("\nTop 3 clientes:\n" + topClientes(pedidos, 3));
        System.out.println("\nMaior em Roupas:\n" + maiorDaCategoria(pedidos, "Roupas").orElse(null));

    }
}
