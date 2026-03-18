package entities;

public class util {
   
    private String nome; 
    private String email;

    public util(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String setNome(String nome) {
        this.nome = nome;
        return nome;
    }

    public String getEmail() {
        return email;
    }
    public String setEmail(String email) {
        this.email = email;
        return email;
        
    }

    public String toString() {
        return nome + ", " + email;
    }
}