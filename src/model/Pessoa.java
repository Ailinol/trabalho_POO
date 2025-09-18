package model;
import java.time.LocalDate;

public abstract class Pessoa {
    protected int id;
    protected String nome;
    protected String email;
    protected String telefone;
    protected String bairro;
    protected LocalDate dataCadastro;
    
    public Pessoa() {
        this.dataCadastro = LocalDate.now();
    }
    
    public Pessoa(String nome, String email, String telefone, String bairro) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.bairro = bairro;
        this.dataCadastro = LocalDate.now();
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }
    
    public LocalDate getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDate dataCadastro) { this.dataCadastro = dataCadastro; }
    
    public abstract String getInfo();
    
    public void atualizarContato(String email, String telefone, String bairro) {
        this.email = email;
        this.telefone = telefone;
        this.bairro = bairro;
    }
}