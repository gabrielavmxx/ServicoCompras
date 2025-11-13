import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    List<Vendavel> V;

    public Carrinho() {
        V = new ArrayList<>();
    }

    public void adicionarVendavel(Vendavel vendavel) {
        V.add(vendavel);
    }

    public Double calculaTotalVenda() {
        double total = 0.0;
        for (int i = 0; i < V.size(); i++) {
            total += V.get(i).getValorVenda(); // chama o método da interface
        }
        return total;
    }

    public void exibeItensCarrinho(){
        for(int i = 0; i< V.size(); i++){
            System.out.println(V.get(i));
        }
    }
}
