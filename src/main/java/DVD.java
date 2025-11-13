public class DVD extends Produto{
    private String nome;
    private String gravadora;

    public DVD(String nome, String gravadora, Integer codigo, Double precoCusto) {
        super(codigo, precoCusto);
        this.nome = nome;
        this.gravadora = gravadora;
    }

    @Override
    public Double getValorVenda() {
        return getPrecoCusto() * 1.20;
    }

    @Override
    public String toString() {
        return "DVD{" +
                "nome='" + nome + '\'' +
                ", gravadora='" + gravadora + '\'' +
                ", valorVenda=" + getValorVenda() +
                '}';
    }

}
