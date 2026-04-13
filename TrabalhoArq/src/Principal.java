import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Principal
{
    Arquivo_Java arqOrdenado, arqReverso, arqRandomico, auxOrdenado, auxReverso, auxRandomico, auxRadix, arquivoParaTeste;

    private PrintWriter arquivoSaida;
    private static final int NUM_REGISTROS = 1024;

    public Principal()
    {
        arqOrdenado = new Arquivo_Java("ordenado.dat");
        arqReverso = new Arquivo_Java("reverso.dat");
        arqRandomico = new Arquivo_Java("randomico.dat");

        auxOrdenado = new Arquivo_Java("auxOrdenado.dat");
        auxReverso = new Arquivo_Java("auxReverso.dat");
        auxRandomico = new Arquivo_Java("auxRandomico.dat");
        arquivoParaTeste = new Arquivo_Java("arquivoTeste.dat");

        auxRadix = new Arquivo_Java("auxRadix.dat");
    }

    //metodo que gerar os arquivos para os teste (funcionando)
    public void gerarArquivos()
    {
        System.out.println("---------- ARQUIVO ORDENADO ----------");
        arqOrdenado.truncate(0);
        arqOrdenado.gerarArquivoOrdenado();
        arqOrdenado.exibirArq();

        System.out.println("---------- ARQUIVO REVERSO ----------");
        arqReverso.truncate(0);
        arqReverso.gerarArquivoReverso();
        arqReverso.exibirArq();

        System.out.println("---------- ARQUIVO RANDOMICO ----------");
        arqRandomico.truncate(0);
        arqRandomico.gerarArquivoRandomico();
        arqRandomico.exibirArq();
    }

    public void gerarArqTexto()
    {
        try
        {
            arquivoSaida = new PrintWriter(new FileWriter("resultado_ordenecao.txt"));
        }
        catch(IOException e)
        {
            System.out.println("Erro ao criar o arquivo de saida.");
            e.printStackTrace();
        }
    }

    //metodo que gera copia dos arquivos reverso e randomico para os arquivos auxiliares (funcionando)
    public void gerarArqCopia()
    {
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("---------- COPIANDO ARQUIVO REVERSO ----------");
        auxReverso.truncate(0);
        auxReverso.copiarArquivo(arqReverso);
        auxReverso.exibirArq();

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("---------- COPIANDO ARQUIVO RANDOMICO ----------");
        auxRandomico.truncate(0);
        auxRandomico.copiarArquivo(arqRandomico);
        auxRandomico.exibirArq();
    }


    public void gerarArqRadix()
    {
        auxRadix.gerarArquivoRadix();
    }


    public void testarArqOrdenado()
    {
        exibirArquivos(arqOrdenado, "Ordenado");

        testeAlgortimos(arqOrdenado, "Inserção direta");
        testeAlgortimos(arqOrdenado, "Inserção binaria");
        testeAlgortimos(arqOrdenado, "Seleção direta");
        testeAlgortimos(arqOrdenado, "Bolha");
        testeAlgortimos(arqOrdenado, "Shake");
        testeAlgortimos(arqOrdenado, "Shell");
        testeAlgortimos(arqOrdenado, "Heap");
        testeAlgortimos(arqOrdenado, "Quick s/ pivo");
        testeAlgortimos(arqOrdenado, "Quick c/ pivo");
        testeAlgortimos(arqOrdenado, "Merge 1a implement");
        testeAlgortimos(arqOrdenado, "Merge 2a implement");
        testeAlgortimos(arqOrdenado, "Counting");
        testeAlgortimos(arqOrdenado, "Bucket");
        testeAlgortimos(arqOrdenado, "Radix");
        testeAlgortimos(arqOrdenado, "Comb");
        testeAlgortimos(arqOrdenado, "Gnome");
        testeAlgortimos(arqOrdenado, "Tim");
    }

    public void testarArqReverso()
    {
        exibirArquivos(arqReverso, "Reverso");

        testeAlgortimos(arqReverso, "Inserção direta");
        testeAlgortimos(arqReverso, "Inserção binaria");
        testeAlgortimos(arqReverso, "Seleção direta");
        testeAlgortimos(arqReverso, "Bolha");
        testeAlgortimos(arqReverso, "Shake");
        testeAlgortimos(arqReverso, "Shell");
        testeAlgortimos(arqReverso, "Heap");
        testeAlgortimos(arqReverso, "Quick s/ pivo");
        testeAlgortimos(arqReverso, "Quick c/ pivo");
        testeAlgortimos(arqReverso, "Merge 1a implement");
        testeAlgortimos(arqReverso, "Merge 2a implement");
        testeAlgortimos(arqReverso, "Counting");
        testeAlgortimos(arqReverso, "Bucket");
        testeAlgortimos(arqReverso, "Radix");
        testeAlgortimos(arqReverso, "Comb");
        testeAlgortimos(arqReverso, "Gnome");
        testeAlgortimos(arqReverso, "Tim");
    }

    public void testarArqRandomico()
    {
        exibirArquivos(arqRandomico, "Randomico");

        testeAlgortimos(arqRandomico, "Inserção direta");
        testeAlgortimos(arqRandomico, "Inserção binaria");
        testeAlgortimos(arqRandomico, "Seleção direta");
        testeAlgortimos(arqRandomico, "Bolha");
        testeAlgortimos(arqRandomico, "Shake");
        testeAlgortimos(arqRandomico, "Shell");
        testeAlgortimos(arqRandomico, "Heap");
        testeAlgortimos(arqRandomico, "Quick s/ pivo");
        testeAlgortimos(arqRandomico, "Quick c/ pivo");
        testeAlgortimos(arqRandomico, "Merge 1a implement");
        testeAlgortimos(arqRandomico, "Merge 2a implement");
        testeAlgortimos(arqRandomico, "Counting");
        testeAlgortimos(arqRandomico, "Bucket");
        testeAlgortimos(arqRandomico, "Radix");
        testeAlgortimos(arqRandomico, "Comb");
        testeAlgortimos(arqRandomico, "Gnome");
        testeAlgortimos(arqRandomico, "Tim");
    }

    private void testeAlgortimos(Arquivo_Java arquivo, String nomeOrdenacao)
    {
        System.out.println("---------- "+nomeOrdenacao+" ----------");

        gerarCopia(arquivoParaTeste, arquivo);
        arquivoParaTeste.initComp();
        arquivoParaTeste.initMov();

        long tempoInicio = System.currentTimeMillis();
        switch(nomeOrdenacao)
        {
            case "Inserção direta":
                arquivoParaTeste.insertionSort();
                break;

            case "Inserção binaria":
                arquivoParaTeste.insercaoBinaria();
                break;

            case "Seleção direta":
                arquivoParaTeste.selecaoDireta();
                break;

            case "Bolha":
                arquivoParaTeste.bubbleSort();
                break;

            case "Shake":
                arquivoParaTeste.shakeSort();
                break;

            case "Shell":
                arquivoParaTeste.shellSort();
                break;

            case "Heap":
                arquivoParaTeste.heapSort();
                break;

            case "Quick s/ pivo":
                arquivoParaTeste.quickSortSemPivo();
                break;

            case "Quick c/ pivo":
                arquivoParaTeste.quickSortComPivo();
                break;

            case "Merge 1a implement":
                arquivoParaTeste.mergeSortI();
                break;

            case "Merge 2a implement":
                arquivoParaTeste.mergeSortR();
                break;

            case "Counting":
                arquivoParaTeste.countingSort();
                break;

            case "Bucket":
                arquivoParaTeste.bucketSort();
                break;

            case "Radix":
                arquivoParaTeste.radixSort();
                break;

            case "Comb":
                arquivoParaTeste.combSort();
                break;

            case "Gnome":
                arquivoParaTeste.gnomeSort();
                break;

            case "Tim":
                arquivoParaTeste.timSort();
                break;

            default:
                System.out.println("Método de ordenação não reconhecido: "+nomeOrdenacao);
                return;
        }
        long tempoFim = System.currentTimeMillis();
        double tempoExecucao = (tempoFim - tempoInicio) / 1000.0;

        System.out.println("Arquivo após a ordenação:");
        arquivoParaTeste.exibirArq();
        System.out.println("Movimentos: " + arquivoParaTeste.getMov());
        System.out.println("Comparações: "+ arquivoParaTeste.getComp());
        System.out.println("Tempo de execução: "+ tempoExecucao);

    }


    //metodo que vai gerar a tabela dentro do arquivo texto com os resultados das ordenacoes
    public void gerarTabela()
    {
        gerarArqTexto();
        arqOrdenado.truncate(0);
        arqOrdenado.gerarArquivoOrdenado();

        arqReverso.truncate(0);
        arqReverso.gerarArquivoReverso();

        arqRandomico.truncate(0);
        arqRandomico.gerarArquivoRandomico();

        arquivoSaida.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        arquivoSaida.printf("%-20s|%42s|%42s|%42s|\n", "Métodos Ordenação", "Arquivo Ordenado", "Arquivo em Ordem Reversa", "Arquivo Randômico");
        arquivoSaida.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        arquivoSaida.printf("%-20s|%7s|%7s|%7s|%7s|%10s|%7s|%7s|%7s|%7s|%10s|%7s|%7s|%7s|%7s|%10s|\n",
                "", "Comp.", "Comp.", "Mov.", "Mov.", "Tempo", "Comp.", "Comp.", "Mov.", "Mov.", "Tempo", "Comp.", "Comp.", "Mov.", "Mov.", "Tempo");
        arquivoSaida.printf("%-20s|%7s|%7s|%7s|%7s|%10s|%7s|%7s|%7s|%7s|%10s|%7s|%7s|%7s|%7s|%10s|\n",
                "", "Prog.", "Equa.", "Prog.", "Equa.", "", "Prog.", "Equa.", "Prog.", "Equa.", "", "Prog.", "Equa.", "Prog.", "Equa.", "");
        arquivoSaida.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

        try
        {
            //chamar os metodos de ordenacao
            testarInsercaoDireta();
            testarInsercaoBinaria();
            testarSelecaoDireta();
            testarBolha();
            testarShake();
            testarShell();
            testarHeap();
            testarQuickSemPivo();
            testarQuickComPivo();
            testarMergeI();
            testarMergeR();
            testarCouting();
            testarBucket();
            testarRadix();
            testarComb();
            testarGnome();
            testarTim();
        }
        catch(Exception e)
        {
            System.out.println("Erro ao executar os métodos de ordenação: "+e.getMessage());
            e.printStackTrace();
        }

        arquivoSaida.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        arquivoSaida.println("Obs: os arquivos contêm "+ NUM_REGISTROS+ " registros.");
        arquivoSaida.close();
        System.out.println("Tabela de resultados gerada com sucesso!!! ***resultado_ordenecao.txt***");

        //fechando arquivos
        arqOrdenado.fecharArq();
        arqReverso.fecharArq();
        arqRandomico.fecharArq();
        auxReverso.fecharArq();
        auxRandomico.fecharArq();
    }

    //metodo que vai gravar linha a linha dentro do arquivo texto
    private void gravarLinha(String metodo, int compOrd, double compEqOrd, int movOrd, double movEqOrd, double tempoOrd,
                             int compRev, double compEqRev, int movRev, double movEqRev, double tempoRev,
                             int compRand, double compEqRand, int movRand, double movEqRand, double tempoRand)
    {
        arquivoSaida.printf("%-20s|%7d|%7.0f|%7d|%7.0f|%10.3f|%7d|%7.0f|%7d|%7.0f|%10.3f|%7d|%7.0f|%7d|%7.0f|%10.3f|\n",
                metodo, compOrd, compEqOrd, movOrd, movEqOrd, tempoOrd,
                compRev, compEqRev, movRev, movEqRev, tempoRev,
                compRand, compEqRand, movRand, movEqRand, tempoRand);
    }


    //--------------- TESTE PARA GERAR TABELA DE SAIDA ---------------

    private void testarInsercaoDireta()
    {
        int compOrd, compRev, compRand;
        int movOrd, movRev, movRand;
        double tempoOrd, tempoRev, tempoRand;
        long tempoInicio, tempoFim;

        //arquivo ordenado
        gerarCopia(auxOrdenado, arqOrdenado);
        auxOrdenado.initComp();
        auxOrdenado.initMov();
        tempoInicio = System.currentTimeMillis();
        auxOrdenado.insertionSort();
        tempoFim = System.currentTimeMillis();
        tempoOrd = (tempoFim - tempoInicio) / 1000.0;
        compOrd = auxOrdenado.getComp();
        movOrd = auxOrdenado.getMov();

        //arquivo reverso
        gerarCopia(auxReverso, arqReverso);
        auxReverso.initComp();
        auxReverso.initMov();
        tempoInicio = System.currentTimeMillis();
        auxReverso.insertionSort();
        tempoFim = System.currentTimeMillis();
        tempoRev = (tempoFim - tempoInicio) / 1000.0;
        compRev = auxReverso.getComp();
        movRev = auxReverso.getMov();

        //arquivo randomico
        gerarCopia(auxRandomico, arqRandomico);
        auxRandomico.initComp();
        auxRandomico.initMov();
        tempoInicio = System.currentTimeMillis();
        auxRandomico.insertionSort();
        tempoFim = System.currentTimeMillis();
        tempoRand = (tempoFim - tempoInicio) / 1000.0;
        compRand = auxRandomico.getComp();
        movRand = auxRandomico.getMov();

        //equacoes
        double compEqOrd = NUM_REGISTROS - 1;
        double movEqOrd = 3 * (NUM_REGISTROS - 1);

        double compEqRev = ((NUM_REGISTROS * NUM_REGISTROS) + NUM_REGISTROS - 4) / 4.0;
        double movEqRev = ((NUM_REGISTROS * NUM_REGISTROS) + 3 * NUM_REGISTROS - 4) / 2.0;

        double compEqRand = ((NUM_REGISTROS * NUM_REGISTROS) + NUM_REGISTROS - 2) / 4.0;
        double movEqRand = (((NUM_REGISTROS * NUM_REGISTROS) + (9 * NUM_REGISTROS)) - 10) / 4.0;

        gravarLinha("Inserção Direta", compOrd, compEqOrd, movOrd, movEqOrd, tempoOrd,
                compRev, compEqRev, movRev, movEqRev, tempoRev,
                compRand, compEqRand, movRand, movEqRand, tempoRand);
    }

    private void testarInsercaoBinaria()
    {
        int compOrd, compRev, compRand;
        int movOrd, movRev, movRand;
        double tempoOrd, tempoRev, tempoRand;
        long tempoInicio, tempoFim;

        //arquivo ordenado
        gerarCopia(auxOrdenado, arqOrdenado);
        auxOrdenado.initComp();
        auxOrdenado.initMov();
        tempoInicio = System.currentTimeMillis();
        auxOrdenado.insercaoBinaria();
        tempoFim = System.currentTimeMillis();
        tempoOrd = (tempoFim - tempoInicio) / 1000.0;
        compOrd = auxOrdenado.getComp();
        movOrd = auxOrdenado.getMov();

        //arquivo reverso
        gerarCopia(auxReverso, arqReverso);
        auxReverso.initComp();
        auxReverso.initMov();
        tempoInicio = System.currentTimeMillis();
        auxReverso.insercaoBinaria();
        tempoFim = System.currentTimeMillis();
        tempoRev = (tempoFim - tempoInicio) / 1000.0;
        compRev = auxReverso.getComp();
        movRev = auxReverso.getMov();

        //arquivo randomico
        gerarCopia(auxRandomico, arqRandomico);
        auxRandomico.initComp();
        auxRandomico.initMov();
        tempoInicio = System.currentTimeMillis();
        auxRandomico.insercaoBinaria();
        tempoFim = System.currentTimeMillis();
        tempoRand = (tempoFim - tempoInicio) / 1000.0;
        compRand = auxRandomico.getComp();
        movRand = auxRandomico.getMov();

        //equacoes
        double compEq = NUM_REGISTROS * (Math.log10(NUM_REGISTROS) - Math.log10(2.71828) + 0.5);
        double movEqOrd = 3 * (NUM_REGISTROS - 1);
        double movEqRev = ((NUM_REGISTROS * NUM_REGISTROS) + 3 * NUM_REGISTROS - 4) / 2.0;
        double movEqRand = ((NUM_REGISTROS * NUM_REGISTROS) + (9 * NUM_REGISTROS) - 10) / 4.0;

        gravarLinha("Inserção Binária", compOrd, compEq, movOrd, movEqOrd, tempoOrd,
                compRev, compEq, movRev, movEqRev, tempoRev,
                compRand, compEq, movRand, movEqRand, tempoRand);
    }

    private void testarSelecaoDireta()
    {
        int compOrd, compRev, compRand;
        int movOrd, movRev, movRand;
        double tempoOrd, tempoRev, tempoRand;
        long tempoInicio, tempoFim;

        //arquivo ordenado
        gerarCopia(auxOrdenado, arqOrdenado);
        auxOrdenado.initComp();
        auxOrdenado.initMov();
        tempoInicio = System.currentTimeMillis();
        auxOrdenado.selecaoDireta();
        tempoFim = System.currentTimeMillis();
        tempoOrd = (tempoFim - tempoInicio) / 1000.0;
        compOrd = auxOrdenado.getComp();
        movOrd = auxOrdenado.getMov();

        //arquivo reverso
        gerarCopia(auxReverso, arqReverso);
        auxReverso.initComp();
        auxReverso.initMov();
        tempoInicio = System.currentTimeMillis();
        auxReverso.selecaoDireta();
        tempoFim = System.currentTimeMillis();
        tempoRev = (tempoFim - tempoInicio) / 1000.0;
        compRev = auxReverso.getComp();
        movRev = auxReverso.getMov();

        //arquivo randomico
        gerarCopia(auxRandomico, arqRandomico);
        auxRandomico.initComp();
        auxRandomico.initMov();
        tempoInicio = System.currentTimeMillis();
        auxRandomico.selecaoDireta();
        tempoFim = System.currentTimeMillis();
        tempoRand = (tempoFim - tempoInicio) / 1000.0;
        compRand = auxRandomico.getComp();
        movRand = auxRandomico.getMov();

        //equacoes
        double compEq = ((NUM_REGISTROS * NUM_REGISTROS) - NUM_REGISTROS) / 2.0;
        double movEqOrd = 3 * (NUM_REGISTROS - 1);
        double movEqRev = ((NUM_REGISTROS * NUM_REGISTROS) / 4.0) + (3 * (NUM_REGISTROS - 1));
        double movEqRand = NUM_REGISTROS * (Math.log10(NUM_REGISTROS) + 0.577216);

        gravarLinha("Seleção Direta", compOrd, compEq, movOrd, movEqOrd, tempoOrd,
                compRev, compEq, movRev, movEqRev, tempoRev,
                compRand, compEq, movRand, movEqRand, tempoRand);
    }

    private void testarBolha()
    {
        int compOrd, compRev, compRand;
        int movOrd, movRev, movRand;
        double tempoOrd, tempoRev, tempoRand;
        long tempoInicio, tempoFim;

        //arquivo ordenado
        gerarCopia(auxOrdenado, arqOrdenado);
        auxOrdenado.initComp();
        auxOrdenado.initMov();
        tempoInicio = System.currentTimeMillis();
        auxOrdenado.bubbleSort();
        tempoFim = System.currentTimeMillis();
        tempoOrd = (tempoFim - tempoInicio) /1000.0;
        compOrd = auxOrdenado.getComp();
        movOrd = auxOrdenado.getMov();

        //arquivo reverso
        gerarCopia(auxReverso, arqReverso);
        auxReverso.initComp();
        auxReverso.initMov();
        tempoInicio = System.currentTimeMillis();
        auxReverso.bubbleSort();
        tempoFim = System.currentTimeMillis();
        tempoRev = (tempoFim - tempoInicio) / 1000.0;
        compRev = auxReverso.getComp();
        movRev = auxReverso.getMov();

        //arquivo randomico
        gerarCopia(auxRandomico, arqRandomico);
        auxRandomico.initComp();
        auxRandomico.initMov();
        tempoInicio = System.currentTimeMillis();
        auxRandomico.bubbleSort();
        tempoFim = System.currentTimeMillis();
        tempoRand = (tempoFim - tempoInicio) / 1000.0;
        compRand = auxRandomico.getComp();
        movRand = auxRandomico.getMov();

        //equacoes
        double compEq = ((NUM_REGISTROS * NUM_REGISTROS) - NUM_REGISTROS) / 2.0;
        double movEqOrd = 0;  //ordenado nao faz movimentacao
        double movEqRev = 3 * (NUM_REGISTROS * NUM_REGISTROS - NUM_REGISTROS) / 2.0;
        double movEqRand = ((NUM_REGISTROS * NUM_REGISTROS) - NUM_REGISTROS) / 2.0;

        gravarLinha("Bolha", compOrd, compEq, movOrd, movEqOrd, tempoOrd,
                compRev, compEq, movRev, movEqRev, tempoRev,
                compRand, compEq, movRand, movEqRand, tempoRand);
    }

    private void testarShake()
    {
        int compOrd, compRev, compRand;
        int movOrd, movRev, movRand;
        double tempoOrd, tempoRev, tempoRand;
        long tempoInicio, tempoFim;

        //arquivo ordenado
        gerarCopia(auxOrdenado, arqOrdenado);
        auxOrdenado.initComp();
        auxOrdenado.initMov();
        tempoInicio = System.currentTimeMillis();
        auxOrdenado.shakeSort();
        tempoFim = System.currentTimeMillis();
        tempoOrd = (tempoFim - tempoInicio) / 1000.0;
        compOrd = auxOrdenado.getComp();
        movOrd = auxOrdenado.getMov();

        //arquivo reverso
        gerarCopia(auxReverso, arqReverso);
        auxReverso.initComp();
        auxReverso.initMov();
        tempoInicio = System.currentTimeMillis();
        auxReverso.shakeSort();
        tempoFim = System.currentTimeMillis();
        tempoRev = (tempoFim - tempoInicio) / 1000.0;
        compRev = auxReverso.getComp();
        movRev = auxReverso.getMov();

        //arquivo randomico
        gerarCopia(auxRandomico, arqRandomico);
        auxRandomico.initComp();
        auxRandomico.initMov();
        tempoInicio = System.currentTimeMillis();
        auxRandomico.shakeSort();
        tempoFim = System.currentTimeMillis();
        tempoRand = (tempoFim - tempoInicio) / 1000.0;
        compRand = auxRandomico.getComp();
        movRand = auxRandomico.getMov();

        //equacoes
        double compEq = ((NUM_REGISTROS * NUM_REGISTROS) - NUM_REGISTROS) / 2.0;
        double movEqOrd = 0;  //ordenado nao faz movimentacao
        double movEqRev = 3 * (NUM_REGISTROS * NUM_REGISTROS - NUM_REGISTROS) / 4.0;
        double movEqRand = 3 * (NUM_REGISTROS * NUM_REGISTROS - NUM_REGISTROS) / 2.0;

        gravarLinha("Shake", compOrd, compEq, movOrd, movEqOrd, tempoOrd,
                compRev, compEq, movRev, movEqRev, tempoRev,
                compRand, compEq, movRand, movEqRand, tempoRand);
    }

    private void testarShell()
    {
        testarOrdenacoes("Shell");
    }

    private void testarHeap()
    {
        testarOrdenacoes("Heap");
    }

    private void testarQuickSemPivo()
    {
        testarOrdenacoes("Quick s/ pivô");
    }

    private void testarQuickComPivo()
    {
        testarOrdenacoes("Quick c/ pivô");
    }

    private void testarMergeR()
    {
        testarOrdenacoes("Merge 2a implement");
    }

    private void testarMergeI()
    {
        testarOrdenacoes("Merge 1a implement");
    }

    private void testarCouting()
    {
        testarOrdenacoes("Couting");
    }

    private void testarBucket()
    {
        testarOrdenacoes("Bucket");
    }

    private void testarRadix()
    {
        testarOrdenacoes("Radix");
    }

    private void testarComb()
    {
        testarOrdenacoes("Comb");
    }

    private void testarGnome()
    {
        testarOrdenacoes("Gnome");
    }

    private void testarTim()
    {
        testarOrdenacoes("Tim");
    }

    private void testarMerge()
    {
        testarOrdenacoes("Merge");
    }

    //metodo que testa as ordenacoes que nao possui equacao
    private void testarOrdenacoes(String nomeOrdenacao)
    {
        int compOrd, compRev, compRand;
        int movOrd, movRev, movRand;
        double tempoOrd, tempoRev, tempoRand;
        long tempoInicio, tempoFim;

        //arquivo ordenado
        gerarCopia(auxOrdenado, arqOrdenado);
        auxOrdenado.initComp();
        auxOrdenado.initMov();
        tempoInicio = System.currentTimeMillis();
        executarOrdenacao(auxOrdenado, nomeOrdenacao);
        tempoFim = System.currentTimeMillis();
        tempoOrd = (tempoFim - tempoInicio) / 1000.0;
        compOrd = auxOrdenado.getComp();
        movOrd = auxOrdenado.getMov();

        //arquivo reverso
        gerarCopia(auxReverso, arqReverso);
        auxReverso.initComp();
        auxReverso.initMov();
        tempoInicio = System.currentTimeMillis();
        executarOrdenacao(auxReverso, nomeOrdenacao);
        tempoFim = System.currentTimeMillis();
        tempoRev = (tempoFim - tempoInicio) / 1000.0;
        compRev = auxReverso.getComp();
        movRev = auxReverso.getMov();

        //arquivo randomico
        gerarCopia(auxRandomico, arqRandomico);
        auxRandomico.initComp();
        auxRandomico.initMov();
        tempoInicio = System.currentTimeMillis();
        executarOrdenacao(auxRandomico, nomeOrdenacao);
        tempoFim = System.currentTimeMillis();
        tempoRand = (tempoFim - tempoInicio) / 1000.0;
        compRand = auxRandomico.getComp();
        movRand = auxRandomico.getMov();

        double compEq = 0, movEq = 0; //nao tem equacao

        gravarLinha(nomeOrdenacao, compOrd, compEq, movOrd, movEq, tempoOrd,
                compRev, compEq, movRev, movEq, tempoRev,
                compRand, compEq, movRand, movEq, tempoRand);
    }

    private void executarOrdenacao(Arquivo_Java arquivo, String nomeOrdenacao)
    {
        switch(nomeOrdenacao)
        {
            case "Shell":
                arquivo.shellSort();
                break;

            case "Heap":
                arquivo.heapSort();
                break;

            case "Quick s/ pivô":
                arquivo.quickSortSemPivo();
                break;

            case "Quick c/ pivô":
                arquivo.quickSortComPivo();
                break;

            case "Merge 1a implement":
                arquivo.mergeSortI();
                break;

            case "Merge 2a implement":
                arquivo.mergeSortR();
                break;

            case "Couting":
                arquivo.countingSort();
                break;

            case "Bucket":
                arquivo.bucketSort();
                break;

            case "Radix":
                arquivo.radixSort();
                break;

            case "Comb":
                arquivo.combSort();
                break;

            case "Gnome":
                arquivo.gnomeSort();
                break;

            case "Tim":
                arquivo.timSort();
                break;
        }
    }

    public void exibirArquivos(Arquivo_Java arquivo, String nomeArquivo)
    {
        System.out.println("---------- Arquivo "+nomeArquivo+" ----------");
        arquivo.exibirArq();
    }

    //metodo para copiar o conteudo das copias para dentro dos arquivos originais (funcionando)
    private void gerarCopia(Arquivo_Java destino, Arquivo_Java origem)
    {
        Registro reg = new Registro();
        destino.truncate(0); //limpando o arquivo de destino
        origem.seekArq(0); //indo para o inicio do arquivo

        while(!origem.eof())
        {
            reg.leDoArq(origem.getArquivo());
            destino.inserirRegNoFinal(reg);
        }
    }
}
