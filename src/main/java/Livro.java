public class Livro extends Produto {
    private String nome;
    private String autor;
    private String isbn;

    public Livro(String nome, String autor, String isbn, Integer codigo, Double precoCusto) {
        super(codigo,precoCusto);
        this.nome = nome;
        this.autor = autor;
        this.isbn = isbn;
    }

    @Override
    public Double getValorVenda(){
        return getPrecoCusto() * 1.10;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "nome='" + nome + '\'' +
                ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                ", valorVenda=" + getValorVenda() +
                '}';
    }
}
