import java.io.IOException;
import java.io.RandomAccessFile;

public class Registro
{
    public final int tf=1022;
    private int numero; //4 bytes
    private char lixo[] = new char[tf]; //2044 bytes

    public Registro(int numero)
    {
        this.numero=numero;
        for (int i=0 ; i<tf ; i++)
            lixo[i]='X';
    }

    public Registro()
    {

    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    //grava um registro no arquivo, a partir da posicao atual do ponteiro
    public void gravaNoArq(RandomAccessFile arquivo)
    {
        try
        {
            arquivo.writeInt(numero);
            for(int i=0 ; i<tf ; i++)
                arquivo.writeChar(lixo[i]);
        }catch(IOException e){}
    }

    //le um registro do nosso arquivo, a partir da posicao atual do ponteiro
    public void leDoArq(RandomAccessFile arquivo)
    {
        try
        {
            numero = arquivo.readInt();
            for(int i=0 ; i<tf ; i++)
                lixo[i]=arquivo.readChar();
        }catch(IOException e){}
    }

    static int length()
    {
        //int numero;                    4 bytes
        //char lixo[] = new char[tf]; 2044 bytes
        //--------------------------------------
        //                            2048 bytes
        return(2048);
    }

    public void exibirReg()
    {
        System.out.println("Numero: " + numero);
        System.out.println("-----------------------------------------------");
    }
}
