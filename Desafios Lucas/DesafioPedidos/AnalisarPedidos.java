
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class AnalisarPedidos {

    public static List<Pedido> filtrar(List<Pedido> pedidos, Predicate<Pedido> cond) {
        return (pedidos == null || cond == null) ? List.of() : pedidos.stream().filter(cond).toList();
    }

    public static Map<String, Double> totalPorCategoria(List<Pedido> pedidos) {
        return (pedidos == null) ? Map.of() : pedidos.stream()
                .filter(Pedido::pago)
                .collect(Collectors.groupingBy(
                        Pedido::categoria,
                        Collectors.summingDouble(Pedido::valor)));
    }

    public static List<String> topClientes(List<Pedido> pedidos, int limite) {
        return (pedidos == null || limite <= 0) ? List.of()
                : pedidos.stream().filter(Pedido::pago)
                        .collect(Collectors.groupingBy(
                                Pedido::cliente,
                                Collectors.summingDouble(Pedido::valor)))
                        .entrySet().stream()
                        .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
                        .limit(limite)
                        .map(Map.Entry::getKey)
                        .toList();
    }

    public static Optional<Pedido> maiorDaCategoria(List<Pedido> pedidos, String categoria) {
        return (pedidos == null || categoria == null || categoria.isBlank()) ? Optional.empty()
                : pedidos.stream()
                        .filter(p -> categoria.equalsIgnoreCase(p.categoria()))
                        .max(Comparator.comparingDouble(Pedido::valor));
    }
}

/*
area de comentarios apenas pra deixar mais limpo

AnalisarPedidos:
 construtor para tratamento de entradas nulas valida os pedidos e permanece as listas que
 possuem dados em uma copia imutavel, nulos fazem uma lista vazia

Filtrar:
 recebe o pedido e uma condição, se for nula ela apenas exibe a lista, se não
 aplica em stream a condição e transforma em uma lista

TotalPorCategoria:
 filtra apenas os pedidos pagos, agrupa pela categoria e soma os valores(double)
 de cada grupo, retornando um mapa(visão, transformando) de categoria(string) para o total

 collet faz uma operação terminal o que quer dizer que ele termina esse fluxo do map,
 o fluxo é dado pelo collectors que atua quase como um sql, e possue suas operações
 como acumular, agrupar ou resumir os elementos de um fluxo em um resultado final

yopClientes:
 checa o limite e devolve conforme o solicitado 0 é nada, filtra os pagos e então agrupa pelo valor 
 em seguida organiza com o entry set comparando os valores organizando os nomes sem ter enhnuma alteração
 e usando o limite como teto pegando o cada par valor-chave e organizando numa lista a ser retornada


MaiordaCategoria:
 se a categoria for nula retorna um Optional vazio, senão filtra os pedidos
 da categoria sem diferenciar maiúsculas e minúsculas e retorna o pedido de
 maior valor dentro de um Optional
*/
