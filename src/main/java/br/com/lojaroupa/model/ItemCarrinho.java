package br.com.lojaroupa.model;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class ItemCarrinho {
    
    private Produto produto;
    
    private int quantidade;
    
    public ItemCarrinho(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }
    
    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
    public BigDecimal getSubtotal() {
        return this.produto.getPreco().multiply(BigDecimal.valueOf(this.quantidade))
                   .setScale(2, RoundingMode.HALF_UP);
    }
}