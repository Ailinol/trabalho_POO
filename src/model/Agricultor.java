package model;
import java.time.LocalDateTime;
import java.util.*;

public class Agricultor extends Usuario {
    private List<Produto> produtos;
    private List<Avaliacao> avaliacoes;
    private double saldo;
    
    public Agricultor() {
        super();
        this.produtos = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
        this.saldo = 0.0;
    }
    
    public Agricultor(String senha) {
        super(senha);
        this.produtos = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
        this.saldo = 0.0;
    }
    
    public Agricultor(String senha, String nome, String email, String telefone, String bairro) {
        super(senha, nome, email, telefone, bairro);
        this.produtos = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
        this.saldo = 0.0;
    }
    
    public Agricultor(List<Produto> produtos, List<Avaliacao> avaliacoes, double saldo) {
        super();
        this.produtos = produtos != null ? produtos : new ArrayList<>();
        this.avaliacoes = avaliacoes != null ? avaliacoes : new ArrayList<>();
        this.saldo = saldo;
    }
    
    public Agricultor(String senha, String nome, String email, String telefone, String bairro,
                      List<Produto> produtos, List<Avaliacao> avaliacoes, double saldo) {
        super(senha, nome, email, telefone, bairro);
        this.produtos = produtos != null ? produtos : new ArrayList<>();
        this.avaliacoes = avaliacoes != null ? avaliacoes : new ArrayList<>();
        this.saldo = saldo;
    }
    
    public List<Produto> getProdutos() { 
        return produtos; 
    }
    public void setProdutos(List<Produto> produtos) { 
        this.produtos = produtos; 
    }
    
    public List<Avaliacao> getAvaliacoes() { 
        return avaliacoes; 
    }
    public void setAvaliacoes(List<Avaliacao> avaliacoes) { 
        this.avaliacoes = avaliacoes; 
    }
    
    public double getSaldo() { 
        return saldo;
    }
    public void setSaldo(double saldo) { 
        this.saldo = saldo; 
    }
    
    
    @Override
    public String getInfo() {
        return "Agricultor: " + getNome() + " - Email: " + getEmail() + 
               " - Produtos: " + produtos.size() + " - Saldo: R$" + saldo;
    }
    
    
    
    public void cadastrarProduto(Produto p) {
        if (p != null) {
            this.produtos.add(p);
        }
    }
    
    
    public void removerProduto(int prodId) {
        produtos.removeIf(p -> p.getId() == prodId);
    }
    
    
    public void atualizarProduto(Produto p) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId() == p.getId()) {
                produtos.set(i, p);
                break;
            }
        }
    }
    
    
    public void receberAvaliacao(Avaliacao a) {
        if (a != null) {
            this.avaliacoes.add(a);
        }
    }
}