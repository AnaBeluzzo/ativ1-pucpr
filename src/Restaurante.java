import java.util.ArrayList;
import java.util.List;

public class Restaurante {
    private List<ItemCardapio> produtos;

    public Restaurante() {
        this.produtos = new ArrayList<>();
    }
    public void adicionaProduto(ItemCardapio itemCardapio) {
        produtos.add(itemCardapio);
    }

    public List<ItemCardapio> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<ItemCardapio> produtos) {
        this.produtos = produtos;
    }
}
