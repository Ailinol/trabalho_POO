package model;
import java.time.LocalDateTime;
import java.util.*;

public class Comprador extends Usuario {
    private List<String> preferenciasCategorias;
    private double saldo;
    private List<Produto> carrinhoCompras;
    
    public Comprador() {
        super();
        this.preferenciasCategorias = new ArrayList<>();
        this.saldo = 0.0;
        this.carrinhoCompras = new ArrayList<>();
    }
    
    public Comprador(String senha) {
        super(senha);
        this.preferenciasCategorias = new ArrayList<>();
        this.saldo = 0.0;
        this.carrinhoCompras = new ArrayList<>();
    }
    
    public Comprador(String senha, String nome, String email, String telefone, String bairro) {
        super(senha, nome, email, telefone, bairro);
        this.preferenciasCategorias = new ArrayList<>();
        this.saldo = 0.0;
        this.carrinhoCompras = new ArrayList<>();
    }
    
    public Comprador(String senha, String nome, String email, String telefone, String bairro, double saldo) {
        super(senha, nome, email, telefone, bairro);
        this.preferenciasCategorias = new ArrayList<>();
        this.saldo = saldo;
        this.carrinhoCompras = new ArrayList<>();
    }
    
    public Comprador(String senha, String nome, String email, String telefone, String bairro, 
                     List<String> preferenciasCategorias, double saldo) {
        super(senha, nome, email, telefone, bairro);
        this.preferenciasCategorias = preferenciasCategorias != null ? preferenciasCategorias : new ArrayList<>();
        this.saldo = saldo;
        this.carrinhoCompras = new ArrayList<>();
    }
    
    public Comprador(String senha, String nome, String email, String telefone, String bairro,
                     List<String> preferenciasCategorias, double saldo, List<Produto> carrinhoCompras) {
        super(senha, nome, email, telefone, bairro);
        this.preferenciasCategorias = preferenciasCategorias != null ? preferenciasCategorias : new ArrayList<>();
        this.saldo = saldo;
        this.carrinhoCompras = carrinhoCompras != null ? carrinhoCompras : new ArrayList<>();
    }
    
    public Comprador(String senha, LocalDateTime ultimoLogin, String status,
                     List<String> preferenciasCategorias, double saldo, List<Produto> carrinhoCompras) {
        super(senha, ultimoLogin, status);
        this.preferenciasCategorias = preferenciasCategorias != null ? preferenciasCategorias : new ArrayList<>();
        this.saldo = saldo;
        this.carrinhoCompras = carrinhoCompras != null ? carrinhoCompras : new ArrayList<>();
    }
    
  
    public List<String> getPreferenciasCategorias() { 
        return preferenciasCategorias; 
    }
    public void setPreferenciasCategorias(List<String> preferenciasCategorias) { 
        this.preferenciasCategorias = preferenciasCategorias; 
    }
    
    public double getSaldo() { 
        return saldo; 
    }
    public void setSaldo(double saldo) { 
        this.saldo = saldo; 
    }
    
    public List<Produto> getCarrinhoCompras() { 
        return carrinhoCompras; 
    }
    public void setCarrinhoCompras(List<Produto> carrinhoCompras) { 
        this.carrinhoCompras = carrinhoCompras; 
    }
    
    @Override
    public String getInfo() {
        return "Comprador: " + getNome() + " - Email: " + getEmail() + 
               " - Carrinho: " + carrinhoCompras.size() + " itens - Saldo: R$" + 
               String.format("%.2f", saldo);
    }
    
    
    
    // Métodos específicos do Comprador
    public void adicionarPreferencia(String categoria) {
        if (categoria != null && !preferenciasCategorias.contains(categoria)) {
            preferenciasCategorias.add(categoria);
        }
    }
    
    public void removerPreferencia(String categoria) {
        preferenciasCategorias.remove(categoria);
    }
    
    public void adicionarProdutoCarrinho(Produto produto) {
        if (produto != null) {
            carrinhoCompras.add(produto);
        }
    }
    
    public void removerProdutoCarrinho(Produto produto) {
        carrinhoCompras.remove(produto);
    }
    
    public void limparCarrinho() {
        carrinhoCompras.clear();
    }
    
    public double calcularTotalCarrinho() {
        return carrinhoCompras.stream()
                .mapToDouble(Produto::getPreco)
                .sum();
    }
    
    public boolean temSaldoSuficiente(double valor) {
        return saldo >= valor;
    }
    
    public boolean debitarSaldo(double valor) {
        if (temSaldoSuficiente(valor)) {
            saldo -= valor;
            return true;
        }
        return false;
    }
    
    public void creditarSaldo(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }
    
    public List<Produto> verRecomendacoes() {
        List<Produto> recomendacoes = new ArrayList<>();
        return recomendacoes;
    }
    
    
    
    public Avaliacao avaliarProduto(Produto p, int nota, String comentario) {
        if (p != null && nota >= 1 && nota <= 5) {
         //   return new Avaliacao(p.getId(), comentario, nota);
        }
        return null;
    }
    
    // Método para buscar produtos (implementação básica)
    public List<Produto> buscarProdutosPorCategoria(String categoria) {
        // TODO: Implementar busca real
        return new ArrayList<>();
    }
}

