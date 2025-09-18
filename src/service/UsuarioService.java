package service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Agricultor;
import model.Comprador;
import model.Pessoa;
import static service.Validacoes.validarEmail;
import static service.Validacoes.validarSenha;

public class UsuarioService {
    private List<Pessoa> usuarios = new ArrayList<>();
    
    // Metodo Responsavel por fazer o cadastro do Agricultor
    public boolean cadastrarAgricultor(String nome, String email, String telefone, String bairro, String senha) {
        if (buscarUsuarioPorEmail(email) != null) {
            JOptionPane.showMessageDialog(
                null,
                "O email '" + email + "' já existe!\nPor favor, verifique o E-mail e volte a tentar",
                "Usuário já cadastrado",
                JOptionPane.ERROR_MESSAGE
            );
            return false;
        }
        
        
        // Validações básicas
        ResultadoValidacao resultadoEmail = validarEmail(email);
        if (!resultadoEmail.valido) {
            JOptionPane.showMessageDialog(null, resultadoEmail.mensagem, "Email inválido", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        ResultadoValidacao resultadoNome = validarEmail(nome);
        if(!resultadoEmail.valido){
            JOptionPane.showMessageDialog(null, resultadoNome.mensagem, "Nome Invalido", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        ResultadoValidacao  resultadoSenha = validarSenha(senha);
        if(!resultadoSenha.valido){
            JOptionPane.showMessageDialog(null, resultadoSenha.mensagem, "Senha invalido", JOptionPane.ERROR_MESSAGE );
            return false;
        }
        
        ResultadoValidacao  resultadoTelefone = validarSenha(telefone);
        if(!resultadoSenha.valido){
            JOptionPane.showMessageDialog(null, resultadoSenha.mensagem, "Senha invalido", JOptionPane.ERROR_MESSAGE );
            return false;
        }
        
        
        
        // Colocando os dados em uma Lista
        try {
            Agricultor agricultor = new Agricultor(senha, nome, email, telefone, bairro);
            agricultor.setId(usuarios.size() + 1);
            
            usuarios.add(agricultor);
            
            JOptionPane.showMessageDialog(
                null,
                "Agricultor '" + nome + "' cadastrado com sucesso!",
                "Cadastro realizado",
                JOptionPane.INFORMATION_MESSAGE
            );
            
            return true;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                null,
                "Erro ao cadastrar agricultor: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
            return false;
        }
    }
    
    
    //Metodo Responsavel pelo Cadastro do Cliente/ Comprador
    public boolean cadastrarComprador(String nome, String email, String telefone, String bairro, String senha){
        if(buscarUsuarioPorEmail(email) != null){
            JOptionPane.showMessageDialog(
                null,
                "O email '" + email + "' já existe!\nPor favor, verifique o E-mail e volte a tentar",
                "Usuário já cadastrado",
                JOptionPane.ERROR_MESSAGE
            );
            return false;
        }
        
        
        
        // Validacoes
        ResultadoValidacao resultado = validarEmail(email);
        if (!resultado.valido) {
            JOptionPane.showMessageDialog(null, resultado.mensagem, "Email inválido", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        ResultadoValidacao resultadoNome = validarEmail(nome);
        if(!resultadoNome.valido){
            JOptionPane.showMessageDialog(null, resultadoNome.mensagem, "Nome Invalido", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
       ResultadoValidacao  resultadoSenha = validarSenha(senha);
        if(!resultadoSenha.valido){
            JOptionPane.showMessageDialog(null, resultadoSenha.mensagem, "Senha invalido", JOptionPane.ERROR_MESSAGE );
            return false;
        }
        
        ResultadoValidacao  resultadoTelefone = validarSenha(telefone);
        if(!resultadoSenha.valido){
            JOptionPane.showMessageDialog(null, resultadoSenha.mensagem, "Senha invalido", JOptionPane.ERROR_MESSAGE );
            return false;
        }
        
        try {
            Comprador comprador = new Comprador(senha, nome, email, telefone, bairro);
            comprador.setId(usuarios.size() + 1);
            
            usuarios.add(comprador);
            
            JOptionPane.showMessageDialog(
                null,
                "Cliente '" + nome + "' cadastrado com sucesso!",
                "Cadastro realizado",
                JOptionPane.INFORMATION_MESSAGE
            );
            
            return true;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                null,
                "Erro ao cadastrar agricultor: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
            return false;
        }
        
        
        
    }
    
    
    
    
    
    public Pessoa buscarUsuarioPorEmail(String email) {
        if (email == null) return null;
        
        for (Pessoa p : usuarios) {
            if (p.getEmail() != null && p.getEmail().equalsIgnoreCase(email)) {
                return p;
            }
        }
        return null;
    }
    
    public List<Pessoa> listarTodosUsuarios() {
        return new ArrayList<>(usuarios);
    }
    
    public boolean removerUsuario(String email) {
        Pessoa usuario = buscarUsuarioPorEmail(email);
        if (usuario != null) {
            usuarios.remove(usuario);
            return true;
        }
        return false;
    }
}
