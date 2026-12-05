public class Fornecedor {

    private int codigo;
    private String nome;
    private String cnpj;

    public Fornecedor(int codigo, String nome, String cnpj) throws ValorInvalidoException {

        if (codigo <= 0) {

            throw new ValorInvalidoException("Código inválido");
        }

        if (nome == null || nome.trim().isEmpty()) {

            throw new ValorInvalidoException("Nome inválido");
        }

        if (cnpj == null || cnpj.trim().isEmpty()) {

            throw new ValorInvalidoException("CNPJ inválido");
        }

        this.codigo = codigo;
        this.nome = nome.trim();
        this.cnpj = cnpj.trim();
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

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    @Override
    public String toString() {
        return "Fornecedor [codigo=" + codigo + ", nome=" + nome + ", cnpj=" + cnpj + "]";
    }

}
