import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Random;

public class Arquivo_Java
{
    private static final String nomeDir = "./Arquivos/";
    private static final int qtdeRegistros = 1024; //depois atualizar para 1024
    private String nomeArquivo;
    private RandomAccessFile arquivo;
    private int comp;
    private int mov;

    public Arquivo_Java(String nomeArquivo)
    {
        try
        {
            arquivo = new RandomAccessFile(nomeDir + nomeArquivo, "rw");
        }
        catch(IOException e)
        {
        }
    }

    public int getComp() {
        return comp;
    }

    public int getMov() {
        return mov;
    }

    public void initComp() {
        comp = 0;
    }

    public void initMov() {
        mov = 0;
    }

    public RandomAccessFile getArquivo() {
        return arquivo;
    }

    public void truncate(long pos) //desloca eof
    {
        try
        {
            arquivo.setLength(pos * Registro.length());
        }
        catch(IOException exc)
        { }
    }

    //semelhante ao feof() da linguagem C
    //verifica se o ponteiro esta no <EOF> do arquivo
    public boolean eof()
    {
        boolean retorno = false;
        try
        {
            if(arquivo.getFilePointer() == arquivo.length())
                retorno = true;
        }
        catch(IOException e)
        { }

        return (retorno);
    }

    public int filesize()
    {
        try
        {
            return (int) (arquivo.length() / Registro.length());
        }
        catch(IOException e)
        {
            return -1;
        }
    }

    //insere um Registro no final do arquivo, passado por parametro
    public void inserirRegNoFinal(Registro reg)
    {
        seekArq(filesize());//ultimo byte
        reg.gravaNoArq(arquivo);
    }

    public void exibirArq()
    {
        int i;
        Registro aux = new Registro();
        seekArq(0);
        i = 0;
        while(!this.eof())
        {
            System.out.println("Posicao " + i);
            aux.leDoArq(arquivo);
            aux.exibirReg();
            i++;
        }
    }

    public void exibirUmRegistro(int pos)
    {
        Registro aux = new Registro();
        seekArq(pos);
        System.out.println("Posicao " + pos);
        aux.leDoArq(arquivo);
        aux.exibirReg();
    }

    public void seekArq(int pos)
    {
        try
        {
            arquivo.seek(pos * Registro.length());
        }
        catch(IOException e)
        { }
    }

    public void gravaArq()
    {
        int numero;
        numero = Entrada.leInteger("Digite o numero");
        while(numero != 0)
        {
            inserirRegNoFinal(new Registro(numero));
            numero = Entrada.leInteger("Digite o codigo");
        }
    }

    public void fecharArq()
    {
        try
        {
            arquivo.close();
        }
        catch(IOException e)
        {
            throw new RuntimeException(e);
        }
    }


    //--------------- METODOS AUXILIARES ---------------

    //encontra o maior valor presente no arquivo
    private int encontrarMaiorNumero()
    {
        int maiorValor = 0;
        Registro reg = new Registro();
        seekArq(0); //indo para o inicio do arquivo

        while(!eof())
        {
            reg.leDoArq(arquivo);
            mov++;
            comp++;
            if(reg.getNumero() > maiorValor)
                maiorValor = reg.getNumero();
        }

        return maiorValor;
    }

    private void insertionSortTim(int left, int right)
    {
        for (int i = left + 1; i <= right; i++)
        {
            Registro temp = new Registro();
            seekArq(i);
            temp.leDoArq(arquivo);
            mov++;

            int j = i - 1;
            Registro regJ = new Registro();

            seekArq(j);
            regJ.leDoArq(arquivo);
            mov++;

            while (j >= left && regJ.getNumero() > temp.getNumero())
            {
                comp++;
                seekArq(j + 1);
                regJ.gravaNoArq(arquivo);
                mov++;

                j--;

                if (j >= left)
                {
                    seekArq(j);
                    regJ.leDoArq(arquivo);
                    mov++;
                }
            }

            seekArq(j + 1);
            temp.gravaNoArq(arquivo);
            mov++;
        }
    }

    private void mergeTim(int l, int m, int r)
    {
        int len1 = m - l + 1;
        int len2 = r - m;

        Registro[] leftArray = new Registro[len1];
        Registro[] rightArray = new Registro[len2];

        for (int i = 0; i < len1; i++) {
            seekArq(l + i);
            leftArray[i] = new Registro();
            leftArray[i].leDoArq(arquivo);
            mov++;
        }
        for (int i = 0; i < len2; i++) {
            seekArq(m + 1 + i);
            rightArray[i] = new Registro();
            rightArray[i].leDoArq(arquivo);
            mov++;
        }

        int i = 0;
        int j = 0;
        int k = l;

        while (i < len1 && j < len2) {
            comp++;
            if (leftArray[i].getNumero() <= rightArray[j].getNumero())
            {
                seekArq(k);
                leftArray[i].gravaNoArq(arquivo);
                mov++;
                i++;
            }
            else {
                seekArq(k);
                rightArray[j].gravaNoArq(arquivo);
                mov++;
                j++;
            }
            k++;
        }

        while (i < len1)
        {
            seekArq(k);
            leftArray[i].gravaNoArq(arquivo);
            mov++;
            i++;
            k++;
        }

        while (j < len2)
        {
            seekArq(k);
            rightArray[j].gravaNoArq(arquivo);
            mov++;
            j++;
            k++;
        }
    }

    //--------------- METODOS DE ORDENACAO ---------------

    //selecao direta (funcionando com 10 registro)
    public void selecaoDireta()
    {
        if(filesize() > 1)
        {
            int posMenor, posAtual = 0, aux;
            Registro regMenor = new Registro();
            Registro regAux = new Registro();


            while(posAtual < filesize()-1)
            {
                posMenor = posAtual;
                aux = posAtual+1;

                seekArq(posMenor);
                regMenor.leDoArq(arquivo); //registro 0
                mov++;

                seekArq(aux);
                while(aux < filesize())
                {
                    regAux.leDoArq(arquivo);
                    mov++;

                    comp++;
                    if(regAux.getNumero() < regMenor.getNumero())
                    {
                        posMenor = aux;
                        seekArq(posMenor);
                        regMenor.leDoArq(arquivo);
                        mov++;
                    }

                    aux++;
                    if(aux < filesize())
                        seekArq(aux);
                }

                //vou para a posicao da troca
                seekArq(posAtual);
                regAux.leDoArq(arquivo);
                mov++;

                if(posMenor != posAtual)
                {
                    seekArq(posMenor);
                    regAux.gravaNoArq(arquivo);
                    mov++;

                    seekArq(posAtual);
                    regMenor.gravaNoArq(arquivo);
                    mov++;
                }

                posAtual++;
            }
        }
    }

    //gnome sort (funcionando com 10 registros)
    public void gnomeSort()
    {
        int posAtual = 1, posAnt=0;

        Registro atual = new Registro();
        Registro ant = new Registro();

        while(posAtual != filesize())
        {
            seekArq(posAnt);
            ant.leDoArq(arquivo);
            mov++;

            seekArq(posAtual);
            atual.leDoArq(arquivo);
            mov++;

            comp++;
            if(atual.getNumero() < ant.getNumero())
            {
                //troca
                seekArq(posAnt);
                atual.gravaNoArq(arquivo);
                mov++;

                seekArq(posAtual);
                ant.gravaNoArq(arquivo);
                mov++;

                //se for maior que zero e trocou volta uma posicao
                if(posAnt > 0)
                {
                    posAtual = posAnt;
                    posAnt--;
                }
                else //se nao apenas anda uma posicao
                {
                    posAnt = posAtual;
                    posAtual++;
                }
            }
            else //se nao trocou anda uma posicao
            {
                posAnt = posAtual;
                posAtual++;
            }
        }
    }

    //couting sort (funcionando com 10 registros)
    public void countingSort()
    {
        int maiorValor = encontrarMaiorNumero();
        int[] contagem = new int[maiorValor+1];

        Registro reg = new Registro();

        //contando a frenquencia de cada numero presente no arquivo
        seekArq(0);
        while(!eof())
        {
            reg.leDoArq(arquivo);
            mov++;
            contagem[reg.getNumero()]++;
        }

        //fazer soma acumulativa
        for(int i=1; i < contagem.length; i++)
            contagem[i] = contagem[i] + contagem[i-1];

        //criando um arquivo auxiliar para armazenar os registro ordenados
        try
        {
            RandomAccessFile arqAux = new RandomAccessFile(nomeDir+"tempCountingSort.dat", "rw");
            int pos = filesize()-1, auxPos; //posicao comecao do ultimo registro do arquivo

            while(pos >= 0)
            {
                seekArq(pos); //estamos indo para o ultimo registro do arquivo principal
                reg.leDoArq(arquivo);
                mov++;

                auxPos = contagem[reg.getNumero()]-1;
                arqAux.seek(auxPos * Registro.length());
                reg.gravaNoArq(arqAux);
                contagem[reg.getNumero()]--;
                pos--;
            }

            //volto os arquivos do inicio
            arqAux.seek(0);
            seekArq(0);

            while(arqAux.getFilePointer() < arqAux.length())
            {
                reg.leDoArq(arqAux);
                reg.gravaNoArq(arquivo);
                mov++;
            }

            arqAux.close();
        }
        catch (IOException e)
        {

        }
    }

    //couting sort por digito
    private void countingSortDigito(int exp)
    {
        int[] contagem = new int[10];
        int digito;

        Registro reg = new Registro();

        //contando a frenquencia de cada digito presente no arquivo
        seekArq(0);
        while(!eof())
        {
            reg.leDoArq(arquivo);
            mov++;

            digito = (reg.getNumero() / exp) % 10;
            contagem[digito]++;
        }

        //soma acumulativa
        for(int i=1; i < contagem.length; i++)
            contagem[i] = contagem[i] + contagem[i-1];


        //criando um arquivo auxiliar para armazenar os registro ordenados
        try
        {
            RandomAccessFile arqAux = new RandomAccessFile(nomeDir+"tempRadixSort.dat", "rw");

            int pos = filesize()-1, auxPos;

            while(pos >= 0)
            {
                seekArq(pos);
                reg.leDoArq(arquivo);
                mov++;

                digito = (reg.getNumero() / exp) % 10;
                auxPos = contagem[digito] - 1;
                arqAux.seek(auxPos * Registro.length());
                reg.gravaNoArq(arqAux);
                contagem[digito]--;
                pos--;
            }

            //regravando ordenado no arquivo original
            arqAux.seek(0);
            seekArq(0);
            while(arqAux.getFilePointer() < arqAux.length())
            {
                reg.leDoArq(arqAux);
                reg.gravaNoArq(arquivo);
                mov++;
            }

            arqAux.close();
        }
        catch (IOException e)
        {

        }
    }

    //radix sort (funcionando com 10 registros)
    public void radixSort()
    {
        int maiorNumero = encontrarMaiorNumero();

        for(int exp=1; maiorNumero / exp > 0; exp = exp * 10)
            countingSortDigito(exp);
    }

    //shell sort (funcionando com 10 registros)
    public void shellSort()
    {
        int dist = 1, pos, aux;
        Registro regAux = new Registro();

        //calculando a distancia de comparacao inicial
        while(dist < filesize())
            dist = 3 * dist + 1;

        dist = dist / 3;
        while(dist > 0)
        {
            for(int i = dist; i < filesize(); i++)
            {
                seekArq(i);
                regAux.leDoArq(arquivo);
                mov++;
                pos = i;

                aux = regAux.getNumero(); //meu aux ta com o valor exato que vamos ordenar
                seekArq(pos-dist);
                regAux.leDoArq(arquivo);
                mov++;

                while(pos >= dist && aux < regAux.getNumero())
                {
                    comp++;
                    seekArq(pos);
                    regAux.gravaNoArq(arquivo);
                    mov++;
                    pos = pos - dist;

                    if(pos - dist >= 0)
                    {
                        seekArq(pos-dist);
                        regAux.leDoArq(arquivo);
                        mov++;
                    }
                }

                comp++;
                seekArq(pos); 
                regAux.setNumero(aux);
                regAux.gravaNoArq(arquivo);
                mov++;
            }
            dist = dist / 3;
        }
    }

    //insertion sort
    public void insertionSort()
    {
        if(filesize() > 1)
        {
            int i, j;
            Registro regAtual = new Registro();
            Registro regAnt = new Registro();

            for(i = 1; i < filesize(); i++)
            {
                seekArq(i);
                regAtual.leDoArq(arquivo);
                mov++;

                j = i - 1;

                seekArq(j);
                regAnt.leDoArq(arquivo);
                mov++;
                boolean continua = true;

                while(j >= 0 && continua)
                {
                    comp++;
                    if(regAnt.getNumero() > regAtual.getNumero())
                    {
                        seekArq(j + 1);
                        regAnt.gravaNoArq(arquivo);
                        mov++;

                        j--;

                        if(j >= 0)
                        {
                            seekArq(j);
                            regAnt.leDoArq(arquivo);
                            mov++;
                        }
                    }
                    else
                        continua = false;
                }

                seekArq(j + 1);
                regAtual.gravaNoArq(arquivo);
                mov++;
            }
        }
    }

    // Inserção Binária
    public void insercaoBinaria()
    {
        if(filesize() > 1)
        {
            int i, j, esq, dir, meio;
            Registro regAtual = new Registro();
            Registro regMeio = new Registro();
            Registro regAnt = new Registro();
            Registro regDesloca = new Registro();

            for(i = 1; i < filesize(); i++)
            {
                seekArq(i);
                regAtual.leDoArq(arquivo);
                mov++;

                seekArq(i - 1);
                regAnt.leDoArq(arquivo);
                mov++;

                comp++;
                if(regAtual.getNumero() < regAnt.getNumero())
                {
                    // BUSCA BINÁRIA
                    esq = 0;
                    dir = i - 1;

                    while(esq <= dir)
                    {
                        meio = (esq + dir) / 2;

                        seekArq(meio);
                        regMeio.leDoArq(arquivo);
                        mov++;

                        comp++;
                        if(regAtual.getNumero() < regMeio.getNumero())
                            dir = meio - 1;
                        else
                            esq = meio + 1;
                    }

                    // DESLOCAMENTO dos elementos maiores para a direita
                    for(j = i - 1; j >= esq; j--)
                    {
                        seekArq(j);
                        regDesloca.leDoArq(arquivo);
                        mov++;

                        seekArq(j + 1);
                        regDesloca.gravaNoArq(arquivo);
                        mov++;
                    }

                    // INSERÇÃO do registro
                    seekArq(esq);
                    regAtual.gravaNoArq(arquivo);
                    mov++;
                }
            }
        }
    }

    // Bubble Sort
    public void bubbleSort()
    {
        int tamanho = filesize();
        if(tamanho > 1)
        {
            boolean trocou = true;
            int fim = tamanho - 1;

            Registro regAtual = new Registro();
            Registro regProx = new Registro();

            while(trocou)
            {
                trocou = false;

                for(int i = 0; i < fim; i++)
                {
                    seekArq(i);
                    regAtual.leDoArq(arquivo);
                    mov++;

                    seekArq(i + 1);
                    regProx.leDoArq(arquivo);
                    mov++;

                    comp++;
                    // Compara os vizinhos
                    if(regAtual.getNumero() > regProx.getNumero())
                    {
                        seekArq(i);
                        regProx.gravaNoArq(arquivo);
                        mov++;

                        seekArq(i + 1);
                        regAtual.gravaNoArq(arquivo);
                        mov++;

                        trocou = true;
                    }
                }

                fim--;
            }
        }
    }

    // Shake Sort
    public void shakeSort()
    {
        int tamanho = filesize();
        if(tamanho > 1)
        {
            boolean trocou = true;
            int inicio = 0;
            int fim = tamanho - 1;

            Registro regAtual = new Registro();
            Registro regProx = new Registro();

            while(trocou && inicio < fim)
            {
                // IDA
                trocou = false;
                for(int i = inicio; i < fim; i++)
                {
                    seekArq(i);
                    regAtual.leDoArq(arquivo);
                    mov++;

                    seekArq(i + 1);
                    regProx.leDoArq(arquivo);
                    mov++;

                    comp++;
                    if(regAtual.getNumero() > regProx.getNumero())
                    {
                        seekArq(i);
                        regProx.gravaNoArq(arquivo);
                        mov++;

                        seekArq(i + 1);
                        regAtual.gravaNoArq(arquivo);
                        mov++;

                        trocou = true;
                    }
                }

                fim--;

                if(trocou)
                {
                    trocou = false;
                    for(int i = fim - 1; i >= inicio; i--)
                    {
                        seekArq(i);
                        regAtual.leDoArq(arquivo);
                        mov++;

                        seekArq(i + 1);
                        regProx.leDoArq(arquivo);
                        mov++;

                        comp++;
                        if(regAtual.getNumero() > regProx.getNumero())
                        {
                            seekArq(i);
                            regProx.gravaNoArq(arquivo);
                            mov++;

                            seekArq(i + 1);
                            regAtual.gravaNoArq(arquivo);
                            mov++;

                            trocou = true;
                        }
                    }
                }

                inicio++;
            }
        }
    }

    // Heap Sort
    public void heapSort(){
        int TL = filesize(),pai,f1, f2,maiorF;
        Registro reg1 = new Registro();
        Registro reg2 = new Registro();

        while (TL > 1)
        {
            for (pai = (TL/2)-1;pai >= 0;pai--)
            {
                f1 = (2*pai) +1;
                f2 = f1+1;
                maiorF = f1;
                if (f2 < TL)
                {
                    seekArq(f1);
                    reg1.leDoArq(arquivo);
                    mov++;

                    reg2.leDoArq(arquivo);
                    mov++;
                    comp++;
                    if(reg2.getNumero() > reg1.getNumero())
                        maiorF = f2;
                }
                seekArq(maiorF);
                reg1.leDoArq(arquivo);
                mov++;

                seekArq(pai);
                reg2.leDoArq(arquivo);
                mov++;

                comp++;
                if(reg1.getNumero() > reg2.getNumero())
                {
                    seekArq(pai);
                    reg1.gravaNoArq(arquivo);
                    mov++;
                    seekArq(maiorF);
                    reg2.gravaNoArq(arquivo);
                    mov++;
                }
            }
            TL--;
            seekArq(0);
            reg1.leDoArq(arquivo);
            mov++;

            seekArq(TL);
            reg2.leDoArq(arquivo);
            mov++;

            seekArq(0);
            reg2.gravaNoArq(arquivo);
            mov++;

            seekArq(TL);
            reg1.gravaNoArq(arquivo);
            mov++;
        }
    }

    // Comb Sort
    public void combSort()
    {
        int tamanho = filesize();
        if(tamanho > 1)
        {
            int gap = tamanho;
            boolean trocou = true;

            Registro regAtual = new Registro();
            Registro regSalto = new Registro();

            while(gap != 1 || trocou)
            {
                // Calcula o próximo salto -> padrão é 1.3
                gap = (int) (gap / 1.3);
                if(gap < 1)
                    gap = 1;

                trocou = false;

                for(int i = 0; i < tamanho - gap; i++)
                {
                    seekArq(i);
                    regAtual.leDoArq(arquivo);
                    mov++;

                    seekArq(i + gap);
                    regSalto.leDoArq(arquivo);
                    mov++;

                    comp++;
                    if(regAtual.getNumero() > regSalto.getNumero())
                    {
                        seekArq(i);
                        regSalto.gravaNoArq(arquivo);
                        mov++;

                        seekArq(i + gap);
                        regAtual.gravaNoArq(arquivo);
                        mov++;

                        trocou = true;
                    }
                }
            }
        }
    }

    // Bucket Sort
    public void bucketSort()
    {
        int n = filesize();

        Registro reg = new Registro();

        seekArq(0);
        reg.leDoArq(arquivo);
        mov++;
        int min = reg.getNumero();
        int max = reg.getNumero();

        for (int i = 1; i < n; i++)
        {
            seekArq(i);
            reg.leDoArq(arquivo);
            mov++;

            comp++;
            if (reg.getNumero() < min)
                min = reg.getNumero();

            comp++;
            if (reg.getNumero() > max)
                max = reg.getNumero();
        }

        if (min != max)
        {
            // Configuração dos Baldes
            int numBaldes = (int) n / 2;
            if (numBaldes == 0) numBaldes = 1;
            int intervalo = (int) (max - min) / numBaldes + 1;

            Arquivo_Java[] baldes = new Arquivo_Java[numBaldes];
            for (int i = 0; i < numBaldes; i++)
            {
                baldes[i] = new Arquivo_Java("balde" + i + ".dat");
                baldes[i].truncate(0);
            }

            for (int i = 0; i < n; i++) {
                seekArq(i);
                reg.leDoArq(arquivo);
                mov++;

                int indiceBalde = (reg.getNumero() - min) / intervalo;
                if (indiceBalde >= numBaldes)
                    indiceBalde = numBaldes - 1;

                baldes[indiceBalde].inserirRegNoFinal(reg);
                mov++;
            }

            for (int i = 0; i < numBaldes; i++) {
                baldes[i].insertionSort();
                comp += baldes[i].getComp();
                mov += baldes[i].getMov();
            }
                truncate(0);

            for (int i = 0; i < numBaldes; i++)
            {
                baldes[i].seekArq(0);
                while (!baldes[i].eof())
                {
                    reg.leDoArq(baldes[i].getArquivo());
                    mov++;
                    inserirRegNoFinal(reg);
                    mov++;
                }

                baldes[i].fecharArq();
                new File("bucket" + i + ".dat").delete();
            }
        }
    }

    public void timSort()
    {
        int n = filesize();

        int RUN = 32; //o ideal com 1024 é 32

        for (int i = 0; i < n; i += RUN)
        {
            int limiteDireito = Math.min((i + RUN - 1), (n - 1));
            insertionSortTim(i, limiteDireito);
        }

        for (int tamanho = RUN; tamanho < n; tamanho = 2 * tamanho)
        {
            for (int esq = 0; esq < n; esq += 2 * tamanho)
            {

                int meio = esq + tamanho - 1;
                int dir = Math.min((esq + 2 * tamanho - 1), (n - 1));

                if (meio < dir) {
                    mergeTim(esq, meio, dir);
                }
            }
        }
    }

    //quick sort sem pivo (funcionando com 10 registros)
    public void quickSortSemPivo()
    {
        quickSp(0, filesize()-1);
    }

    private void quickSp(int inicio, int fim)
    {
        int i = inicio, j = fim;
        boolean flag = true, flagWhile = true;

        Registro auxIni = new Registro();
        Registro auxFim = new Registro();

        while(i < j)
        {
            seekArq(i);
            auxIni.leDoArq(arquivo);
            mov++;
            seekArq(j);
            auxFim.leDoArq(arquivo);
            mov++;

            if(flag)
            {
                while(i < j && auxIni.getNumero() <= auxFim.getNumero())
                {
                    comp++;
                    i++;
                    seekArq(i);
                    auxIni.leDoArq(arquivo);
                    mov++;
                }
            }
            else
            {
                while(i < j  && auxFim.getNumero() >= auxIni.getNumero())
                {
                    comp++;
                    j--;
                    seekArq(j);
                    auxFim.leDoArq(arquivo);
                    mov++;
                }
            }

            if(i <= j)
            {
                seekArq(i);
                auxFim.gravaNoArq(arquivo);
                mov++;
                seekArq(j);
                auxIni.gravaNoArq(arquivo);
                mov++;
                flag = !flag;
            }
        }

        if(inicio < i-1)
            quickSp(inicio, i-1);
        if(j+1 < fim)
            quickSp(j+1, fim);
    }

    //quick sort com pivo (funcionando com 10 registros)
    public void quickSortComPivo()
    {
        quickCp(0, filesize()-1);
    }

    private void quickCp(int inicio, int fim)
    {
        int i=inicio, j=fim, posPivo = (inicio+fim)/2;

        Registro auxIni = new Registro();
        Registro auxFim = new Registro();
        Registro auxPivo = new Registro();

        seekArq(posPivo);
        auxPivo.leDoArq(arquivo);
        mov++;

        while(i < j)
        {
            seekArq(i);
            auxIni.leDoArq(arquivo);
            mov++;
            seekArq(j);
            auxFim.leDoArq(arquivo);
            mov++;

            comp++;
            while(auxIni.getNumero() < auxPivo.getNumero())
            {
                i++;
                seekArq(i);
                auxIni.leDoArq(arquivo);
                mov++;
                comp++;
            }

            comp++;
            while(auxFim.getNumero() > auxPivo.getNumero())
            {
                j--;
                seekArq(j);
                auxFim.leDoArq(arquivo);
                mov++;
                comp++;
            }

            if(i <= j)
            {
                seekArq(i);
                auxFim.gravaNoArq(arquivo);
                mov++;
                i++;

                seekArq(j);
                auxIni.gravaNoArq(arquivo);
                mov++;
                j--;
            }
        }

        if(inicio < j)
            quickCp(inicio, j);
        if(i < fim)
            quickCp(i, fim);
    }

    public void mergeSortR()
    {
        Arquivo_Java arq = new Arquivo_Java( "Arq.dat");
        particaoR(0,filesize()-1,arq);
    }

    private void particaoR(int esq, int dir, Arquivo_Java arq)
    {
        if (esq<dir){
            int meio = (esq+dir)/2;
            particaoR(esq,meio,arq);
            particaoR(meio+1,dir,arq);
            fusaoR(esq,meio,meio+1,dir,arq);
        }
    }

    private void fusaoR(int ini1, int fim1, int ini2, int fim2, Arquivo_Java arq)
    {
        int i=ini1, j=ini2, k=0;
        Registro reg1 = new Registro();
        Registro reg2 = new Registro();

        seekArq(i);
        reg1.leDoArq(arquivo);

        seekArq(j);
        reg2.leDoArq(arquivo);

        arq.seekArq(0);

        mov+=2;

        while (i <= fim1 && j<=fim2)
        {
            if(reg1.getNumero() < reg2.getNumero()){
                reg1.gravaNoArq(arq.getArquivo());
                i++;
                seekArq(i);
                reg1.leDoArq(arquivo);
                k++;
                mov+=2;
            }
            else{
                reg2.gravaNoArq(arq.arquivo);
                j++;
                seekArq(j);
                reg2.leDoArq(arquivo);
                k++;
                mov+=2;
            }
            comp++;
        }

        seekArq(i);
        while(i <= fim1){
            reg1.leDoArq(arquivo);
            reg1.gravaNoArq(arq.getArquivo());
            i++;
            k++;
            mov+=2;
        }

        seekArq(j);
        while (j <= fim2){
            reg2.leDoArq(arquivo);
            reg2.gravaNoArq(arq.getArquivo());
            j++;
            k++;
            mov+=2;
        }

        arq.seekArq(0);
        seekArq(ini1);
        for (i =0 ; i<k;i++) {
            reg1.leDoArq(arq.getArquivo());
            reg1.gravaNoArq(arquivo);
            mov+=2;
        }
    }

    public void mergeSortI()
    {
        Arquivo_Java arq1 = new Arquivo_Java("Arq1.dat");
        Arquivo_Java arq2 = new Arquivo_Java("Arq2.dat");

        int seq=1, tl = filesize();
        while(seq <= tl/2){
            particaoI(arq1,arq2,tl);
            fusaoI(arq1,arq2,seq);
            seq = seq*2;
        }

    }

    private void particaoI(Arquivo_Java arq1, Arquivo_Java arq2, int tl) {
        Registro reg = new Registro();
        int meio = tl/2;

        arq1.seekArq(0);
        arq2.seekArq(0);

        seekArq(0);

        for (int i=0; i<meio; i++){
            reg.leDoArq(arquivo);
            reg.gravaNoArq(arq1.getArquivo());
            mov++;
        }
        for (int i=meio; i < tl;i++){
            reg.leDoArq(arquivo);
            reg.gravaNoArq(arq2.getArquivo());
            mov++;
        }
    }

    private void fusaoI(Arquivo_Java arq1, Arquivo_Java arq2, int seq)
    {
        int aux = seq,i=0,j=0;
        Registro reg1 = new Registro();
        Registro reg2 = new Registro();

        seekArq(0);

        arq1.seekArq(0);
        reg1.leDoArq(arq1.getArquivo());
        arq2.seekArq(0);
        reg2.leDoArq(arq2.getArquivo());
        mov+=2;

        while(!eof()){
            while(i<seq && j<seq){
                if(reg1.getNumero() < reg2.getNumero()){
                    reg1.gravaNoArq(arquivo);
                    reg1.leDoArq(arq1.getArquivo());
                    mov+=2;
                    i++;
                }
                else {
                    reg2.gravaNoArq(arquivo);
                    reg2.leDoArq(arq2.getArquivo());
                    mov+=2;
                    j++;
                }
                comp++;
            }

            while(i<seq){
                reg1.gravaNoArq(arquivo);
                reg1.leDoArq(arq1.getArquivo());
                mov+=2;
                i++;
            }
            while (j<seq){
                reg2.gravaNoArq(arquivo);
                reg2.leDoArq(arq2.getArquivo());
                mov+=2;
                j++;
            }
            seq = aux+seq;
        }
    }

    //--------------- GERAR ARQUIVOS (ORDENADO, REVERSO, RANDOMICO E COPIAS) ---------------

    //gerando copia do arquivo
    public void copiarArquivo(Arquivo_Java origem)
    {
        origem.seekArq(0);  // posiciona o ponteiro no inicio do arquivo de origem

        while(!origem.eof())  //verifica eof da origem
        {
            Registro reg = new Registro();
            reg.leDoArq(origem.getArquivo());
            inserirRegNoFinal(reg);
        }
    }

    //gerando arquivo ordenado
    public void gerarArquivoOrdenado()
    {
        for(int i=1; i<=qtdeRegistros; i++)
            inserirRegNoFinal(new Registro(i));
    }

    //gerando arquivo reverso
    public void gerarArquivoReverso()
    {
        for(int i=qtdeRegistros; i>=1; i--)
            inserirRegNoFinal(new Registro(i));
    }

    //gerando arquivo randomico
    public void gerarArquivoRandomico()
    {
        Random rand = new Random();

        for(int i=1; i<=qtdeRegistros; i++)
            inserirRegNoFinal(new Registro(rand.nextInt(qtdeRegistros)+1)); //depois mudar o bound para 1000 ou mais
    }

    //gerando arquivo com digitos para o radix
    public void gerarArquivoRadix()
    {
        Random rand = new Random();

        for(int i=1; i<=10; i++)
            inserirRegNoFinal(new Registro(rand.nextInt(1000)+1));
    }

    public void executa()
    {
        gravaArq();
        exibirArq();
    }
}
