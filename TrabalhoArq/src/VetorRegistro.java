public class VetorRegistro {
    private Registro[] array;
    private int tamanho;

    // Começa com uma capacidade pequena para economizar memória
    public VetorRegistro() {
        this.array = new Registro[10];
        this.tamanho = 0;
    }

    // Adiciona um novo registro e aumenta o vetor se necessário
    public void add(Registro r) {
        if (tamanho == array.length) {
            aumentarCapacidade();
        }
        array[tamanho] = r;
        tamanho++;
    }

    // Pega o registro de uma posição
    public Registro get(int index) {
        if (index < 0 || index >= tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido");
        }
        return array[index];
    }

    // Substitui o registro de uma posição
    public void set(int index, Registro r) {
        if (index < 0 || index >= tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido");
        }
        array[index] = r;
    }

    // Retorna a quantidade de elementos atuais
    public int size() {
        return tamanho;
    }

    // Método privado que dobra o tamanho do vetor quando ele enche
    private void aumentarCapacidade() {
        Registro[] novoArray = new Registro[array.length * 2];
        for (int i = 0; i < array.length; i++) {
            novoArray[i] = array[i];
        }
        this.array = novoArray;
    }
}