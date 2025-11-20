package Controllers;

import java.util.Arrays;

public class SortMetodos {
    
    public void sortbubble(int[] numeros){
        int[] cp = Arrays.copyOf(numeros, numeros.length);
        for (int i = 0; i < cp.length; i++) {
            for (int j = 0; j < cp.length; j++) {
                if (cp[i] < cp[j]){
                    int temp = cp[i];
                    cp[i] = cp[j];
                    cp[j] = temp;
                }
            }
        }
    }

    public void sortbubbleAscendente(int[] numeros){
        
        for (int i = 0; i < numeros.length-1; i++) {
            for (int j = i+1; j < numeros.length -1 -i; j++) {
                if (numeros[j] > numeros[j + 1]){
                    int aux = numeros[j + 1];
                    numeros[j +1 ] = numeros[j];
                    numeros[j] = aux;

                }        
            }
            
        }
    }

    public void sortShell(int[] numeros){
        int n = numeros.length;

        for (int gap = n/2; gap>= 1; gap/=2){
            //Insertion
            for (int i = gap; i < n; i++) {
                int temp = numeros[i];
                int j = i;
                
                while (j >= gap && numeros[j-gap] > temp){
                    numeros[j] = numeros[j - gap];
                    j -= gap;
                }
                numeros[j] = temp;
                
            }
        }
        

    }

    public void mergeSort(int[] array, int izquierda, int derecha,boolean pasos) {
        if (izquierda < derecha) {
            int medio = (izquierda + derecha) / 2;

            // Divide el arreglo en dos mitades
            mergeSort(array, izquierda, medio,pasos);
            mergeSort(array, medio + 1, derecha,pasos);

            // Fusiona las dos mitades
            merge(array, izquierda, medio, derecha);

        }
    }

    
    private void merge(int[] array, int izquierda, int medio, int derecha) {
        int n1 = medio - izquierda + 1;
        int n2 = derecha - medio;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = array[izquierda + i];
        for (int j = 0; j < n2; j++)
            R[j] = array[medio + 1 + j];

        int i = 0, j = 0;
        int k = izquierda;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            array[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            array[k] = R[j];
            j++;
            k++;
        }
    }
}
