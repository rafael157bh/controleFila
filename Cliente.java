public class Cliente { // ← CLASSE Cliente
    private String nome; // ← ATRIBUTO
    private int senha;
    private int guiche;
    private String atendente;

    public Cliente(String nome, int senha) { // ← MÉTODO CONSTRUTOR
        this.nome = nome;
        this.senha = senha;
    }

    // MÉTODOS SETTERS
    public void setGuiche(int guiche) {
        this.guiche = guiche;
    }

    public void setAtendente(String atendente) {
        this.atendente = atendente;
    }

    // MÉTODOS GETTERS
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

    // MÉTODO toString para exibir o cliente
    @Override
    public String toString() {
        String info = nome + " (Senha: " + senha + ")";
        if (guiche > 0 && atendente != null) {
            info += " - Atendido no guichê " + guiche + " por " + atendente;
        }
        return info;
    }
}
