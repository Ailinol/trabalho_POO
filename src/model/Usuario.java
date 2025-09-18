package model;
import java.time.LocalDateTime;

public abstract class Usuario extends Pessoa {
    private String senha;
    private LocalDateTime ultimoLogin;
    private String status;
    
    public Usuario() {
        super();
        this.status = "ATIVO";
        this.ultimoLogin = null;
    }
    
    public Usuario(String senha) {
        super();
        this.senha = senha;
        this.status = "ATIVO";
        this.ultimoLogin = null;
    }
    
    public Usuario(String senha, String nome, String email, String telefone, String bairro) {
        super(nome, email, telefone, bairro);
        this.senha = senha;
        this.status = "ATIVO";
        this.ultimoLogin = null;
    }
    
    public Usuario(String senha, LocalDateTime ultimoLogin, String status) {
        super();
        this.senha = senha;
        this.ultimoLogin = ultimoLogin;
        this.status = status;
    }
    
    public String getSenha() { 
        return senha; 
    }
    public void setSenha(String senha) { 
        this.senha = senha; 
    }
    
    public LocalDateTime getUltimoLogin() { 
        return ultimoLogin; 
    }
    public void setUltimoLogin(LocalDateTime ultimoLogin) { 
        this.ultimoLogin = ultimoLogin; 
    }
    
    public String getStatus() { 
        return status; 
    }
    public void setStatus(String status) { 
        this.status = status; 
    }
    
    public boolean login(String senha) {
        if (this.senha != null && this.senha.equals(senha)) {
            this.ultimoLogin = LocalDateTime.now();
            return true;
        }
        return false;
    }
    
    public void logout() {
    }
    
    public void atualizarSenha(String novaSenha) {
        this.senha = novaSenha;
    }
}