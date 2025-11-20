import java.util.List;
import java.util.concurrent.Callable;

import javax.naming.spi.DirStateFactory.Result;

import Controllers.SortMetodos;
import models.Results;

public class App {
    public static void main(String[] args) throws Exception {

        //long inicio_millis = System.currentTimeMillis();
        /* 
        long inicio = System.nanoTime();
        for (int i = 0; i < 100000; i++) {
            String s = "Numero: " + i;
            System.out.println(s);
        }

        long fin = System.nanoTime();
        System.out.println("Tiempo transcurrido: " + ((fin - inicio)/1_000_000_000.0) + " segundos ");
        System.out.println("Tiempo transcurrido: " + ((fin - inicio)/1000000000L) + " segundos ");
        double a = (fin - inicio)/1_000_000_000.0;
        Results result = new Results(1,"imprimir 100000",a); */

        /*Callable<Void> funCallable = () ->{
            funcion1();
            return null;
        };*/

        //Results r =  BenchMarking.medir_tiempo(funCallable);
        //System.out.println(r);

        int[] originalArray = generate(50000);

        int[] array1000 = new int[1000];
        System.arraycopy(originalArray, 0, array1000, 0, 1000);

        int[] array5000 = new int[5000];
        System.arraycopy(originalArray, 0, array5000, 0, 5000);

        int[] array10000 = new int[10000];
        System.arraycopy(originalArray, 0, array10000, 0, 10000);

        int[][] arrays = {array1000,array5000,array10000,originalArray};
        SortMetodos sorter = new SortMetodos();

        for (int[] array : arrays){
            int size = array.length;
            Callable<Void> funCallable = () -> {
                sorter.sortbubble(array);
                return null;
            };
            Results r =  BenchMarking.medir_tiempo(funCallable,size,"Medir tiempo de sortbubble" );
            System.out.println(r);
        }

        for (int[] array : arrays){
            int size = array.length;
            Callable<Void> funCallable = () -> {
                sorter.sortbubbleAscendente(array10000);
                return null;
            };
            Results r =  BenchMarking.medir_tiempo(funCallable,size,"Medir tiempo de sortbubble" );
            System.out.println(r);
        }

        for (int[] array : arrays){
            int size = array.length;
            Callable<Void> funCallable = () -> {
                sorter.sortShell(array);
                return null;
            };
            Results r =  BenchMarking.medir_tiempo(funCallable,size,"Medir tiempo de sortbubble" );
            System.out.println(r);
        }

        for (int[] array : arrays){
            int size = array.length;
            Callable<Void> funCallable = () -> {
                sorter.mergeSort(array, size, size, false);
                return null;
            };
            Results r =  BenchMarking.medir_tiempo(funCallable,size,"Medir tiempo de sortbubble" );
            System.out.println(r);
        }

    }

    public static void funcion1(){
        for (int i = 0; i < 100000; i++) {
            String s = "Numero: " + i;
            System.out.println(s);
        }

    }

    public static int[] generate(int size){
        int[] numeros = new int[size];
        for (int i = 0; i < size; i++) {
            numeros[i] =(int)(Math.random()*10000);
        }
        return numeros;
    }

}
