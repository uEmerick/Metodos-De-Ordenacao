import java.util.Random;

public class Lista
{
    private No inicio;
    private No fim;

    public Lista(){ inicializar();}

    public void inicializar()
    {
        inicio = null;
        fim = null;
    }

    public  No getInicio()
    {
        return inicio;
    }

    public No getFim()
    {
        return fim;
    }

    public void setInicio()
    {
        this.inicio = inicio;
    }

    public void setFim()
    {
        this.fim = fim;
    }

    public void initPrograma(int[] vetor)
    {
        inicializar();
        inserirComVetor(vetor);
        System.out.println("*** LISTA INICIAL ***");
        exibir();
    }

    public void inserir(int info)
    {
        No novo = new No(info);

        if (inicio == null)
            inicio = fim = novo;
        else
        {
            fim.setProx(novo);
            novo.setAnt(fim);
            fim = novo;
        }
    }

    public void inserirComVetor(int[] vetor)
    {
        for(int i = 0; i < vetor.length; i++)
            inserir(vetor[i]);
    }

    public void exibir()
    {
        No aux = inicio;

        System.out.print("LISTA: ");
        while(aux != null)
        {
            if(aux.getProx() != null)
                System.out.print(aux.getInfo() + " -> ");
            else
                System.out.print(aux.getInfo());

            aux = aux.getProx();
        }
        System.out.println("\n");
    }

    // ------------------ METODOS AUXILIARES --------------------

    //metodo para descobrir maior valor da lista
    private int maiorValor()
    {
        No aux = inicio;
        int maior = inicio.getInfo();

        while(aux != null)
        {
            if(aux.getInfo() > maior)
                maior = aux.getInfo();
            aux = aux.getProx();
        }

        return maior;
    }

    //metodo para decobrir o tamanho da minha lista
    private int tamanhoLista()
    {
        No aux = inicio;
        int cont = 0;

        while(aux != null)
        {
            cont++;
            aux = aux.getProx();
        }

        return cont;
    }

    //metodo para posiciona o ponteiro no indice desejado
    private No posicionarNo(int indice)
    {
        if(indice >= 0 && indice < tamanhoLista())
        {
            No aux = inicio;
            int cont = 0;

            while(cont < indice)
            {
                aux = aux.getProx();
                cont++;
            }

            return aux;
        }
        return null;
    }

    private void insertionSortTim(int esq, int dir) {

        int i, j, temp;

        for (i = esq + 1; i <= dir; i++)
        {
            temp = posicionarNo(i).getInfo();
            j = i - 1;

            while (j >= esq && posicionarNo(j).getInfo() > temp)
            {
                posicionarNo(j + 1).setInfo(posicionarNo(j).getInfo());
                j--;
            }

            posicionarNo(j + 1).setInfo(temp);
        }
    }

    private void mergeTim(int esq, int meio, int dir)
    {
        int len1 = meio - esq + 1;
        int len2 = dir - meio;

        int[] esqArray = new int[len1];
        int[] dirArray = new int[len2];

        for (int i = 0; i < len1; i++)
            esqArray[i] = posicionarNo(esq + i).getInfo();

        for (int i = 0; i < len2; i++)
            dirArray[i] = posicionarNo(meio + 1 + i).getInfo();

        int i = 0, j = 0, k = esq;

        while (i < len1 && j < len2)
        {
            if (esqArray[i] <= dirArray[j])
            {
                posicionarNo(k).setInfo(esqArray[i]);
                i++;
            }
            else
            {
                posicionarNo(k).setInfo(dirArray[j]);
                j++;
            }

            k++;
        }

        while (i < len1)
        {
            posicionarNo(k).setInfo(esqArray[i]);
            i++;
            k++;
        }

        while (j < len2)
        {
            posicionarNo(k).setInfo(dirArray[j]);
            j++;
            k++;
        }
    }

    //metodo usado para dividir a lista em blocos para o merge sort
    private void particao(Lista lista1, Lista lista2, int seq)
    {
        int i;
        int turno = 1;
        No aux = this.inicio;
        No novoNo;
        No fimLista1 = null;
        No fimLista2 = null;

        while (aux != null)
        {
            for (i = 0; i < seq && aux != null; i++) {
                novoNo = new No(aux.getInfo());

                if (turno == 1) {
                    if (lista1.inicio == null) {
                        lista1.inicio = novoNo;
                    } else {
                        fimLista1.setProx(novoNo);
                        novoNo.setAnt(fimLista1);
                    }
                    fimLista1 = novoNo;
                } else {
                    if (lista2.inicio == null) {
                        lista2.inicio = novoNo;
                    } else {
                        fimLista2.setProx(novoNo);
                        novoNo.setAnt(fimLista2);
                    }
                    fimLista2 = novoNo;
                }
                aux = aux.getProx();
            }

            if (turno == 1)
                turno = 2;

            else
                turno = 1;
        }
    }

    //metodo para fundir os blocos ordenado do merge sort
    private void fusao(Lista lista1, Lista lista2, int seq, int TL)
    {
        int i, j, k=0;

        No aux1 = lista1.inicio;
        No aux2 = lista2.inicio;
        No auxK = this.inicio;

        while (k < TL)
        {
            i = 0;
            j = 0;

            while (i < seq && j < seq && aux1 != null && aux2 != null)
            {
                if (aux1.getInfo() < aux2.getInfo())
                {
                    auxK.setInfo(aux1.getInfo());
                    aux1 = aux1.getProx();
                    i++;
                }
                else
                {
                    auxK.setInfo(aux2.getInfo());
                    aux2 = aux2.getProx();
                    j++;
                }
                auxK = auxK.getProx();
                k++;
            }

            // Despeja as sobras do bloco da lista1
            while (i < seq && aux1 != null)
            {
                auxK.setInfo(aux1.getInfo());
                aux1 = aux1.getProx();
                auxK = auxK.getProx();
                i++;
                k++;
            }

            // Despeja as sobras do bloco da lista2
            while (j < seq && aux2 != null)
            {
                auxK.setInfo(aux2.getInfo());
                aux2 = aux2.getProx();
                auxK = auxK.getProx();
                j++;
                k++;
            }
        }
    }

    //metodo que cria uma lista auxiliar
    private void preencheLista(Lista listaAux, int tl)
    {
        for(int i=0; i < tl; i++)
            listaAux.inserir(0);
    }

    // ------------------ IMPLEMENTAR OS METODOS DE ORDENACAO --------------------

    //Inserção Direta
    public void insertionSort()
    {
        if (inicio != null && inicio.getProx() != null)
        {
            No atual = inicio.getProx();
            int valorAtual;
            No p;

            while (atual != null)
            {
                valorAtual = atual.getInfo();
                p = atual.getAnt();

                while (p != null && p.getInfo() > valorAtual)
                {
                    p.getProx().setInfo(p.getInfo());
                    p = p.getAnt();
                }

                if (p == null)
                    inicio.setInfo(valorAtual);
                else
                    p.getProx().setInfo(valorAtual);

                atual = atual.getProx();
            }
        }
    }

    //Inserção Binária
    public void binaryInsertionSort()
    {
        if (inicio != null && inicio.getProx() != null)
        {
            No atual = inicio.getProx();
            int tamanhoOrdenado = 1;
            int valorAtual, esq, dir, meio, nTrocas;
            No noMeio, p;

            while (atual != null)
            {
                valorAtual = atual.getInfo();
                esq = 0;
                dir = tamanhoOrdenado - 1;

                while (esq <= dir)
                {
                    meio = esq + (dir - esq) / 2;
                    noMeio = inicio;

                    for (int i = 0; i < meio; i++)
                        noMeio = noMeio.getProx();

                    if (valorAtual < noMeio.getInfo())
                        dir = meio - 1;
                    else
                        esq = meio + 1;
                }

                if (esq < tamanhoOrdenado)
                {
                    p = atual.getAnt();
                    nTrocas = tamanhoOrdenado - esq;

                    for (int i = 0; i < nTrocas; i++)
                    {
                        p.getProx().setInfo(p.getInfo());
                        p = p.getAnt();
                    }

                    if (p == null)
                        inicio.setInfo(valorAtual);
                    else
                        p.getProx().setInfo(valorAtual);
                }

                atual = atual.getProx();
                tamanhoOrdenado++;
            }
        }
    }

    //selecao direta
    public void selecaoDireta() {
        if (inicio != null) {
            No aux = inicio;
            No aux2 = null;
            No posMenor = null;

            while (aux.getProx() != null) {
                posMenor = aux;
                aux2 = aux.getProx();

                while (aux2 != null) {
                    if (aux2.getInfo() < posMenor.getInfo())
                        posMenor = aux2;

                    aux2 = aux2.getProx();
                }

                //troca
                int temp = aux.getInfo();
                aux.setInfo(posMenor.getInfo());
                posMenor.setInfo(temp);

                aux = aux.getProx();
            }
        }
    }

    //Bolha
    public void bubbleSort() {

        if (inicio != null && inicio.getProx() != null)
        {
            boolean flag = true;
            No atual = null;
            No auxFim = null;
            int temp;

            while (flag)
            {
                flag = false;
                atual = inicio;

                while (atual.getProx() != auxFim) {

                    if (atual.getInfo() > atual.getProx().getInfo()) {

                        temp = atual.getInfo();
                        atual.setInfo(atual.getProx().getInfo());
                        atual.getProx().setInfo(temp);

                        flag = true;
                    }

                    atual = atual.getProx();
                }

                auxFim = atual;
            }
        }
    }

    //Shake
    public void shakeSort()
    {
        if (inicio != null && inicio.getProx() != null)
        {

            boolean flag = true;
            No atual;
            No auxInicio = null;
            No auxFim = null;
            int temp;

            while (flag) {
                flag = false;

                if (auxInicio == null)
                    atual = inicio;
                else
                    atual = auxInicio.getProx();

                while (atual.getProx() != auxFim) {
                    if (atual.getInfo() > atual.getProx().getInfo())
                    {

                        temp = atual.getInfo();
                        atual.setInfo(atual.getProx().getInfo());
                        atual.getProx().setInfo(temp);

                        flag = true;
                    }

                    atual = atual.getProx();
                }

                if (flag)
                {
                    auxFim = atual;
                    flag = false;

                    atual = atual.getAnt();

                    while (atual != null && atual.getAnt() != auxInicio) {
                        if (atual.getInfo() < atual.getAnt().getInfo()) {

                            temp = atual.getInfo();
                            atual.setInfo(atual.getAnt().getInfo());
                            atual.getAnt().setInfo(temp);

                            flag = true;
                        }
                        atual = atual.getAnt();
                    }
                }

                auxInicio = atual;
            }
        }
    }

    //merge sort primeira implementacao (I - iterativo)
    public void mergeSortI()
    {
        int TL = tamanhoLista();
        int seq;
        Lista lista1;
        Lista lista2;

        if (TL > 1)
        {
            seq = 1;

            while (seq < TL)
            {
                lista1 = new Lista();
                lista2 = new Lista();

                particao(lista1, lista2, seq);
                fusao(lista1, lista2, seq, TL);

                seq = seq * 2;
            }
        }
    }

    //merge sort segunda implementacao (R - recursivo)
    public void mergeSortR()
    {
        int tl = tamanhoLista();
        Lista listaAux = new Lista();

        preencheLista(listaAux, tl);
        mergeSr(0, tl-1, listaAux);
    }

    private void mergeSr(int esq, int dir, Lista listaAux)
    {
        if(esq < dir)
        {
            int meio = (esq+dir)/2;
            mergeSr(esq, meio, listaAux);
            mergeSr(meio+1, dir, listaAux);
            fusaoMergeR(esq, meio, meio+1, dir, listaAux);
        }
    }

    //metodo que faz a fusao dos blocos ordenados do merge sort recursivo
    private void fusaoMergeR(int ini1, int fim1, int ini2, int fim2, Lista listaAux)
    {
        int i = ini1, j = ini2, k = 0;

        //posicionando
        No no1 = posicionarNo(ini1);
        No no2 = posicionarNo(ini2);
        No noK = listaAux.getInicio(); //recebendo o inicio da nossa lista auxiliar

        while(i <= fim1 && j <= fim2)
        {
            if(no1.getInfo() < no2.getInfo())
            {
               noK.setInfo(no1.getInfo());
               no1 = no1.getProx();
               i++;
            }
            else
            {
                noK.setInfo(no2.getInfo());
                no2 = no2.getProx();
                j++;
            }
            k++;
            noK = noK.getProx();
        }

        while(i <= fim1)
        {
            noK.setInfo(no1.getInfo());
            no1 = no1.getProx();
            noK = noK.getProx();
            i++;
            k++;
        }
        while(j <= fim2)
        {
            noK.setInfo(no2.getInfo());
            no2 = no2.getProx();
            noK = noK.getProx();
            j++;
            k++;
        }

        //falta finalizar
        no1 = posicionarNo(ini1);
        noK = listaAux.getInicio();
        for(int cont=0; cont < k; cont++)
        {
            no1.setInfo(noK.getInfo());
            no1 = no1.getProx();
            noK = noK.getProx();
        }
    }

    //Bucket
    public void bucketSort()
    {
        if (inicio != null && inicio.getProx() != null)
        {
            int min = inicio.getInfo();
            int max = inicio.getInfo();
            int quantidade = 0;
            int numBaldes, intervalo, valor, indiceBalde;
            No aux = inicio;
            No auxBalde;
            NoBalde inicioBaldes;
            NoBalde atualBalde;
            NoBalde tempBalde;
            Lista listaDoBalde;

            while (aux != null)
            {
                quantidade++;
                if (aux.getInfo() < min)
                    min = aux.getInfo();
                if (aux.getInfo() > max)
                    max = aux.getInfo();
                aux = aux.getProx();
            }

            if (min != max)
            {
                numBaldes = quantidade / 2;
                if (numBaldes == 0)
                    numBaldes = 1;
                intervalo = (max - min) / numBaldes + 1;

                inicioBaldes = new NoBalde();
                atualBalde = inicioBaldes;
                for (int i = 1; i < numBaldes; i++)
                {
                    atualBalde.setProx(new NoBalde());
                    atualBalde = atualBalde.getProx();
                }

                aux = inicio;
                while (aux != null)
                {
                    valor = aux.getInfo();
                    indiceBalde = (valor - min) / intervalo;

                    tempBalde = inicioBaldes;
                    for (int i = 0; i < indiceBalde; i++)
                        tempBalde = tempBalde.getProx();

                    tempBalde.getBalde().inserir(valor);

                    aux = aux.getProx();
                }

                atualBalde = inicioBaldes;
                aux = inicio;

                while (atualBalde != null)
                {
                    listaDoBalde = atualBalde.getBalde();

                    if (listaDoBalde.inicio != null)
                    {

                        listaDoBalde.insertionSort();

                        auxBalde = listaDoBalde.inicio;

                        while (auxBalde != null)
                        {
                            aux.setInfo(auxBalde.getInfo());
                            aux = aux.getProx();
                            auxBalde = auxBalde.getProx();
                        }
                    }
                    atualBalde = atualBalde.getProx();
                }
            }
        }
    }

    //Comb
    public void combSort()
    {
        if (inicio != null && inicio.getProx() != null)
        {
            int tamanho = tamanhoLista();
            int gap = tamanho;
            boolean trocou = true;

            while (gap > 1 || trocou) {

                // Calcula o novo tamanho
                gap = (int) (gap / 1.3);

                if (gap < 1)
                    gap = 1;

                trocou = false;
                No aux1 = inicio;
                No aux2 = inicio;

                for (int i = 0; i < gap; i++)
                    if (aux2 != null)
                        aux2 = aux2.getProx();

                while (aux2 != null)
                {
                    if (aux1.getInfo() > aux2.getInfo())
                    {
                        int temp = aux1.getInfo();
                        aux1.setInfo(aux2.getInfo());
                        aux2.setInfo(temp);

                        trocou = true;
                    }

                    aux1 = aux1.getProx();
                    aux2 = aux2.getProx();
                }
            }
        }
    }

    //Tim
    public void timSort()
    {
        int n = tamanhoLista();

        if(n > 1)
        {
            // O tamanho padrão de um RUN no mundo real é 32.
            // Como a nossa lista de teste tem só 10 elementos, vamos usar RUN = 4
            int RUN = 4;

            for (int i = 0; i < n; i += RUN)
            {
                int left = i;
                int right = Math.min((i + RUN - 1), (n - 1));
                insertionSortTim(left, right);
            }

            for (int size = RUN; size < n; size = 2 * size)
            {
                for (int left = 0; left < n; left += 2 * size)
                {
                    int mid = left + size - 1;
                    int right = Math.min((left + 2 * size - 1), (n - 1));

                    if (mid < right)
                        mergeTim(left, mid, right);
                }
            }
        }
    }

    //counting sort
    public void countingSort()
    {
        if(inicio != null)
        {
            int maiorValor = maiorValor();
            int[] vetorContagem = new int[maiorValor + 1];

            //adicionando no vetor a quantidade de vezes que um elemento aparece na lista
            No aux = inicio;
            while(aux != null)
            {
                vetorContagem[aux.getInfo()]++;
                aux = aux.getProx();
            }

            for(int i = 1; i < vetorContagem.length; i++)
                vetorContagem[i] = vetorContagem[i] + vetorContagem[i -1];

            //vetor auxiliar para guardar os elementos ordenados
            int vetorAux[] = new int[tamanhoLista()];

            aux = fim;
            while(aux != null)
            {
                vetorAux[vetorContagem[aux.getInfo()] - 1] = aux.getInfo();
                vetorContagem[aux.getInfo()]--;
                aux = aux.getAnt();
            }

            //atualizando a lista com os valores ordenados
            aux = inicio;
            int i = 0;
            while(aux != null)
            {
                aux.setInfo(vetorAux[i]);
                aux = aux.getProx();
                i++;
            }
        }
    }

    //counting sort por digito para o radix sort
    private void countingSortDigito(int exp)
    {
        int[] vetorContagem = new int[10]; //vetor de 0 a 9 que são os digitos validos
        int digito = 0;

        No aux = inicio;
        while(aux != null) //contando a quantidade de vezes que cada digito aparece
        {
            digito = (aux.getInfo() / exp) % 10;
            vetorContagem[digito]++;
            aux = aux.getProx();
        }

        //soma acumulativa
        for(int i = 1; i < vetorContagem.length; i++)
            vetorContagem[i] = vetorContagem[i] + vetorContagem[i-1];

        //vetor auxiliar para guardar os elementos ordenados
        int[] vetorAux = new int[tamanhoLista()];
        aux = fim;
        while(aux != null)
        {
            digito = (aux.getInfo() / exp) % 10;
            vetorAux[vetorContagem[digito] - 1] = aux.getInfo();
            vetorContagem[digito]--;
            aux = aux.getAnt();
        }

        //atualizando a lista com os valores ordenados
        aux = inicio;
        int i = 0;
        while(aux != null)
        {
            aux.setInfo(vetorAux[i]);
            aux = aux.getProx();
            i++;
        }
    }

    //radix sort
    public void radixSort()
    {
        if(inicio != null && inicio.getProx() != null)
        {
            int maiorValor = maiorValor();

            for(int exp=1; maiorValor / exp > 0; exp = exp * 10)
                countingSortDigito(exp);
        }
    }

    //gnome sort
    public void gnomeSort()
    {
        if(inicio != null && inicio.getProx() != null)
        {
            No ant = inicio;
            No atual = inicio.getProx();

            while(atual != null)
            {
                if(atual.getInfo() < ant.getInfo())
                {
                    int temp = atual.getInfo();
                    atual.setInfo(ant.getInfo());
                    ant.setInfo(temp);

                    if(ant.getAnt() != null)
                    {
                        atual = ant;
                        ant = ant.getAnt();
                    }
                    else
                    {
                        ant = atual;
                        atual = atual.getProx();
                    }
                }
                else
                {
                    ant = atual;
                    atual = atual.getProx();
                }
            }
        }
    }

    //shell sort
    public void shellSort()
    {
        if(inicio != null)
        {
            int dist = 1, pos, aux;
            No atual = null;

            //calculando a distancia do intervalo de comparacao
            while(dist < tamanhoLista())
                dist = 3 * dist + 1;

            dist = dist / 3;
            while(dist > 0)
            {
                for(int i=dist; i < tamanhoLista(); i++)
                {
                    atual = posicionarNo(i);
                    aux = atual.getInfo();
                    pos = i;

                    while(pos >= dist && aux < posicionarNo(pos-dist).getInfo())
                    {
                        atual = posicionarNo(pos);
                        atual.setInfo(posicionarNo(pos-dist).getInfo());
                        pos = pos - dist;
                    }

                    atual = posicionarNo(pos);
                    atual.setInfo(aux);
                }
                dist = dist / 3;
            }
        }
    }

    // Heap
    public void heapSort()
    {
        int pai, fesq, fdir, maior, aux, tl = tamanhoLista();
        No noEsq, noDir, noPai, noMaior;

        while(tl > 1)
        {
            for(pai = tl/2-1; pai>=0; pai--)
            {
                fesq = 2*pai+1;
                fdir = fesq + 1;
                maior = fesq;

                if(fdir < tl)
                {
                    noEsq = posicionarNo(fesq);
                    noDir = posicionarNo(fdir);

                    if(noDir.getInfo() > noEsq.getInfo())
                        maior = fdir;
                }

                noPai = posicionarNo(pai);
                noMaior = posicionarNo(maior);
                if(noMaior.getInfo() > noPai.getInfo())
                {
                    aux = noPai.getInfo();
                    noPai.setInfo(noMaior.getInfo());
                    noMaior.setInfo(aux);
                }
            }
            tl--;
            noPai = posicionarNo(0); //fui para a posicao do comeco
            noMaior = posicionarNo(tl); //fui para ultima posicao

            //trocando a ultima posicao com a primeira
            aux = noPai.getInfo();
            noPai.setInfo(noMaior.getInfo());
            noMaior.setInfo(aux);
        }
    }

    //quick sort sem pivo
    public void quickSortSemPivo()
    {
        quickSp(0, tamanhoLista() - 1);
    }

    private void quickSp(int ini, int fim)
    {
        int i = ini, j = fim, aux;
        boolean flag = true;

        No auxIni = posicionarNo(ini);
        No auxFim = posicionarNo(fim);

        while(i < j)
        {
            if(flag)
            {
                while(i < j && auxIni.getInfo() <= auxFim.getInfo())
                {
                    auxIni = auxIni.getProx();
                    i++;
                }
            }
            else
            {
                while(i < j && auxFim.getInfo() >= auxIni.getInfo())
                {
                    auxFim = auxFim.getAnt();
                    j--;
                }
            }

            //troca
            aux = auxIni.getInfo();
            auxIni.setInfo(auxFim.getInfo());
            auxFim.setInfo(aux);
            flag = !flag;
        }

        if(ini < i-1)
            quickSp(ini, i-1);
        if(j+1 < fim)
            quickSp(j+1, fim);
    }

    //quick sort com pivo
    public void quickSortComPivo()
    {
        quickCp(0, tamanhoLista() - 1);
    }

    private void quickCp(int ini, int fim)
    {
        int i=ini, j=fim, aux, pivo;

        No auxIni = posicionarNo(ini);
        No auxFim = posicionarNo(fim);
        No auxPivo = posicionarNo((ini+fim)/2);

        pivo = auxPivo.getInfo();

        while(i < j)
        {
            while(i < j && auxIni.getInfo() < pivo)
            {
                auxIni = auxIni.getProx();
                i++;
            }
            while(i < j && auxFim.getInfo() > pivo)
            {
                auxFim = auxFim.getAnt();
                j--;
            }

            //troca
            if(i <= j)
            {
                aux = auxIni.getInfo();
                auxIni.setInfo(auxFim.getInfo());
                auxFim.setInfo(aux);

                auxIni = auxIni.getProx();
                i++;
                auxFim = auxFim.getAnt();
                j--;
            }
        }

        if(ini < j)
            quickCp(ini, j);
        if(fim > i)
            quickCp(i, fim);
    }
}
