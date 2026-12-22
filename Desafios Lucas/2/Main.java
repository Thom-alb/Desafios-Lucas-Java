//receber um array, deste array aplicar em um for each, um filter e um map, 
//porem estas funções devem ser feitas em function

//paralelo com interface funcional 
// predicate<T>: recebe t e retorna boolean, bom para filtro
// function<T, R> : recebe t e retorna r, ele aplica a função desenvolvida, bom para transformar
// consumer<T> : recebe t e retorna nada, bom pra for each

//quadro de guia
// predicate - filter | function - map | consumer - for each

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    static List<Integer> numeros = List.of(1, 2, 4, 5, 6, 7, 8, 10, 14, 20);

    // um metodo que retorna o tipo e a lista definida do tipo, nos parametros ele
    // recebe a lista e a condição da lista
    public static <T> List<T> filtro(List<T> lista, Predicate<T> cond) {
        List<T> resultado = new ArrayList<>();
        // recebe a lista e aplica a ação no item que no caso é uma condição
        paraCada(lista, item -> {
            if (cond.test(item)) {
                resultado.add(item);
            }
        });
        return resultado;
    }

    // o metodo retorna a tipagem e o resultado, desta vez o resultado é aplicado
    // como uma lsita,
    // já que ele tem uma ação real imposta sobre ele
    public static <T, R> List<R> transforma(List<T> lista, Function<T, R> mudanca) {
        List<R> resultado = new ArrayList<>();
        for (T item : lista) {
            R itemTransformado = mudanca.apply(item);
            resultado.add(itemTransformado);
        }

        return resultado;
    }

    // recebe o tipo retorna nada, nos parametros é a lista e a ação desejada ou
    // condição
    public static <T> void paraCada(List<T> lista, Consumer<T> acao) {
        // passa por cada tipo de item dentro da lista recebida e valida se a ação foi
        // aceita dado o item
        for (T item : lista) {
            acao.accept(item);
        }
    }

    public static void main(String[] args) {
        // filtro(numeros, n -> n > 1 || n == 2 || n % 2 != 0);
        // transforma(numeros, n -> "porcentagens: " + n / 100 + "%");

        System.out.println("----------");
        paraCada(filtro(numeros, n -> n > 1 && n == 2 || n % 2 != 0), System.out::println);
        System.out.println("----------");
        paraCada(transforma(numeros, n -> "porcentagens: " + (double) n / 100 + "%"), System.out::println);
        System.out.println("----------");
        paraCada(numeros, System.out::println);
    }
}
