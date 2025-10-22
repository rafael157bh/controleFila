
//Classe que representa o cliente do banco
public class Cliente {
    private String nome;
    private int senha;
    private int guiche;
    private String atendente;

    public Cliente(String nome, int senha) {
        this.nome = nome;
        this.senha = senha;
    }

    public void setGuiche(int guiche) {
        this.guiche = guiche;
    }

    public void setAtendente(String atendente) {
        this.atendente = atendente;
    }

    public int getGuiche() {
        return guiche;
    }

    public String getAtendente() {
        return atendente;
    }

    public String getNome() {
        return nome;
    }

    public int getSenha() {
        return senha;
    }

    @Override
    public String toString() {
        String info = nome + " (Senha: " + senha + ")";
        if (guiche > 0 && atendente != null) {
            info += " - Atendido no guichê " + guiche + " por " + atendente;
        }
        return info;
    }
}

