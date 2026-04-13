public class No {

    private int info;
    private No prox;
    private No ant;

    public No(int info)
    {
        this.info = info;
        this.ant = this.prox = null;
    }

    public int getInfo(){ return info; }

    public void setInfo(int info){ this.info = info; }

    public No getAnt(){ return ant; }

    public void setAnt(No ant){ this.ant = ant; }

    public No getProx(){ return prox; }

    public void setProx(No prox){ this.prox = prox; }
}
