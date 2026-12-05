import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Repositorio<T> {

    private ArrayList<T> itens;

    public Repositorio() {

        this.itens = new ArrayList<>();
    }

    public void adicionar(T item) {

        itens.add(item);
    }

    public List<T> listar() {

        return new ArrayList<>(itens);
    }

    public T obter(int indice) {

        return itens.get(indice);
    }

    public List<T> buscar(Predicate<T> criterio) {

        List<T> encontrados = new ArrayList<>();

        for (T item : itens) {

            if (criterio.test(item)) {

                encontrados.add(item);
            }
        }

        return encontrados;
    }

    public void ordenar(Comparator<T> criterio) {

        itens.sort(criterio);
    }

    public <R> R transformar(T item, Function<T, R> funcao) {

        return funcao.apply(item);
    }

    public void paraCada(Consumer<T> acao) {

        for (T item : itens) {

            acao.accept(item);
        }
    }

    public void gerar(Supplier<T> gerador, int quantidade) {

        for (int i = 0; i < quantidade; i++) {

            itens.add(gerador.get());
        }
    }

    public int tamanho() {

        return itens.size();
    }

}
