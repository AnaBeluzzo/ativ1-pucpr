import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String nomeCLiente;
    private List<ItemCardapio> produtos;

    public Pedido(String nomeCLiente) {
        this.nomeCLiente = nomeCLiente;
        this.produtos = new ArrayList<>();
    }
    public void adicionaProduto(ItemCardapio itemCardapio) {
        produtos.add(itemCardapio);
    }
    public List<ItemCardapio> getProdutos() {
        return produtos;
    }
    public String getNomeCLiente() {
        return nomeCLiente;
    }
    public void setNomeCLiente(String nomeCLiente) {
        this.nomeCLiente = nomeCLiente;
    }
    public double calcularSubtotal() {
        double total = 0;
        for (ItemCardapio itemCardapio : produtos) {
            total += itemCardapio.getPreco();
        }
        return total;
    }
    public double calcularTaxaServico(){
        return calcularSubtotal() * 0.10;
    }
    public double CalcularValorTotal(){
        return calcularSubtotal() + calcularTaxaServico();
    }
    public void imprimirNotaFiscal(){
        System.out.println("Nome: " + nomeCLiente);
        for (ItemCardapio itemCardapio : produtos) {
            System.out.println(itemCardapio.toString());
        }

    }


}
