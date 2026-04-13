public class NoBalde {
    private Lista balde;
    private NoBalde prox;

    public NoBalde() {
        this.balde = new Lista();
        this.prox = null;
    }

    public Lista getBalde() { return balde; }
    public NoBalde getProx() { return prox; }
    public void setProx(NoBalde prox) { this.prox = prox; }
}