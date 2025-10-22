public class FilaBanco { // ← CLASSE FilaBanco
    private Cliente[] fila; // ← VETOR fila de OBJETOS Cliente
    private int inicio, fim, tamanho;

    public FilaBanco(int capacidade) { // ← MÉTODO CONSTRUTOR
        fila = new Cliente[capacidade];
        inicio = fim = tamanho = 0;
    }

    public boolean estaCheia() { // ← MÉTODO
        return tamanho == fila.length;
    }

    public boolean estaVazia() { // ← MÉTODO
        return tamanho == 0;
    }

    public void entrarNaFila(Cliente cliente) { // ← MÉTODO
        if (estaCheia()) throw new IllegalStateException("Fila cheia");
        fila[fim] = cliente;
        fim = (fim + 1) % fila.length;
        tamanho++;
    }

    public Cliente atenderCliente() { // ← MÉTODO
        if (estaVazia()) throw new IllegalStateException("Fila vazia");
        Cliente atendido = fila[inicio];
        inicio = (inicio + 1) % fila.length;
        tamanho--;
        return atendido;
    }

    public Cliente[] listarFila() { // ← MÉTODO que retorna VETOR
        Cliente[] lista = new Cliente[tamanho];
        for (int i = 0; i < tamanho; i++) {
            lista[i] = fila[(inicio + i) % fila.length];
        }
        return lista;
    }
}
