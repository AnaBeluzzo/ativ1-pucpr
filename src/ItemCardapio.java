public class ItemCardapio {
    private String prato;
    private double preco;

    public ItemCardapio(String prato, double preco) {
        this.prato = prato;
        this.preco = preco;
    }
    public String getPrato() {
        return this.prato;
    }
    public void setPrato(String prato) {
        this.prato = prato;
    }
    public double getPreco() {
        return this.preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }
    @Override
    public String toString() {
        return "Cardapio [prato=" + prato + ", preco=" + preco + "]";
        }
  }
