import java.util.Random;
import java.util.function.Supplier;

public class GeradorProdutos implements Supplier<Produto> {

    private static final String[] NOMES = { "Notebook", "Mouse", "Teclado", "Monitor", "Cadeira", "Mesa", "Headset",
            "Webcam", "Impressora", "Pen drive" };
    private static final String[] CATEGORIAS = { "Informática", "Móveis", "Periféricos", "Acessórios" };

    private int proximoCodigo;
    private Random sorteio;

    public GeradorProdutos(int codigoInicial) {

        this.proximoCodigo = codigoInicial;
        this.sorteio = new Random();
    }

    @Override
    public Produto get() {

        String nome = NOMES[sorteio.nextInt(NOMES.length)] + " " + proximoCodigo;
        String categoria = CATEGORIAS[sorteio.nextInt(CATEGORIAS.length)];
        int quantidade = sorteio.nextInt(21);
        double preco = Math.round((10 + sorteio.nextDouble() * 2990) * 100) / 100.0;

        try {

            Produto produto = new Produto(proximoCodigo, nome, categoria, quantidade, preco);

            proximoCodigo++;

            return produto;

        } catch (ValorInvalidoException e) {

            throw new IllegalStateException(e.getMessage());
        }
    }

    public int getProximoCodigo() {
        return proximoCodigo;
    }

    public void setProximoCodigo(int proximoCodigo) {
        this.proximoCodigo = proximoCodigo;
    }

}
