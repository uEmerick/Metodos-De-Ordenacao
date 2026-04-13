public class Main
{
    public static void main(String[] args)
    {
        Lista lista = new Lista();

        int[] vetor = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};

        System.out.println("--------------------------------------------------------------------------------------------\n");
        lista.initPrograma(vetor);
        lista.insertionSort();
        System.out.println("*** LISTA APOS ORDENACAO INSERCAO DIRETA  ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.binaryInsertionSort();
        System.out.println("*** LISTA APÓS ORDENAÇÃO INSERÇÃO BINÁRIA ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.selecaoDireta();
        System.out.println("*** LISTA APOS ORDENACAO SELECAO DIRETA ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.bubbleSort();
        System.out.println("*** LISTA APÓS ORDENAÇÃO BOLHA ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.shakeSort();
        System.out.println("*** LISTA APÓS ORDENAÇÃO SHAKE ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.shellSort();
        System.out.println("*** LISTA APOS ORDENACAO SHELL SORT ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.heapSort();
        System.out.println("*** LISTA APOS ORDENACAO HEAP SORT ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.quickSortSemPivo();
        System.out.println("*** LISTA APOS ORDENACAO QUICK SORT SEM PIVO ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.quickSortComPivo();
        System.out.println("*** LISTA APOS ORDENACAO QUICK SORT COM PIVO ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.mergeSortI();
        System.out.println("*** LISTA APOS ORDENACAO MERGE SORT 1º IMPLEMENTAÇÃO ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.mergeSortR();
        System.out.println("*** LISTA APOS ORDENACAO MERGE SORT 2º IMPLEMENTAÇÃO ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.countingSort();
        System.out.println("*** LISTA APOS ORDENACAO COUNTING SORT ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.bucketSort();
        System.out.println("*** LISTA APOS ORDENACAO BUCKET SORT ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.radixSort();
        System.out.println("*** LISTA APOS ORDENACAO RADIX SORT ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.combSort();
        System.out.println("*** LISTA APOS ORDENACAO COMB SORT ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.gnomeSort();
        System.out.println("*** LISTA APOS ORDENACAO GNOME SORT ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");

        lista.initPrograma(vetor);
        lista.timSort();
        System.out.println("*** LISTA APOS ORDENACAO TIM SORT ***");
        lista.exibir();
        System.out.println("--------------------------------------------------------------------------------------------\n");
    }
}