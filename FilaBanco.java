
//classe que representa a fila do banco
public class FilaBanco {
    //vetor que armazena os obj do cliente
    private Cliente[] fila;
    private int inicio, fim, tamanho;

    public FilaBanco(int capacidade) {
        fila = new Cliente[capacidade];
        inicio = fim = tamanho = 0;
    }

    public boolean estaCheia() {
        return tamanho == fila.length;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public void entrarNaFila(Cliente cliente) {
        if (estaCheia()) throw new IllegalStateException("Fila cheia");
        fila[fim] = cliente;
        fim = (fim + 1) % fila.length;
        tamanho++;
    }

    public Cliente atenderCliente() {
        if (estaVazia()) throw new IllegalStateException("Fila vazia");
        Cliente atendido = fila[inicio];
        inicio = (inicio + 1) % fila.length;
        tamanho--;
        return atendido;
    }

    public Cliente[] listarFila() {
        Cliente[] lista = new Cliente[tamanho];
        for (int i = 0; i < tamanho; i++) {
            lista[i] = fila[(inicio + i) % fila.length];
        }
        return lista;
    }

}
