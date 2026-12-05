import java.text.Normalizer;

public class Produto {

    private int codigo;
    private String nome;
    private String categoria;
    private int quantidade;
    private double preco;

    public Produto(int codigo, String nome, String categoria, int quantidade, double preco)
            throws ValorInvalidoException {

        if (codigo <= 0) {

            throw new ValorInvalidoException("Código inválido");
        }

        if (nome == null || nome.trim().isEmpty()) {

            throw new ValorInvalidoException("Nome inválido");
        }

        if (categoria == null || categoria.trim().isEmpty()) {

            throw new ValorInvalidoException("Categoria inválida");
        }

        if (quantidade < 0) {

            throw new ValorInvalidoException("Quantidade inválida");
        }

        if (preco <= 0) {

            throw new ValorInvalidoException("Preço inválido");
        }

        this.codigo = codigo;
        this.nome = nome.trim();
        this.categoria = categoria.trim();
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public boolean pertenceCategoria(String outraCategoria) {

        return simplificar(categoria).equals(simplificar(outraCategoria));
    }

    private String simplificar(String texto) {

        String semAcento = Normalizer.normalize(texto.trim(), Normalizer.Form.NFD).replaceAll("\\p{M}", "");

        return semAcento.toLowerCase();
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Produto [codigo=" + codigo + ", nome=" + nome + ", categoria=" + categoria + ", quantidade="
                + quantidade + ", preco=R$ " + String.format("%.2f", preco) + "]";
    }

}
