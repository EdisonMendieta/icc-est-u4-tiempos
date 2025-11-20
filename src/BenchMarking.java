

import java.util.concurrent.Callable;

import models.Results;

public class BenchMarking {

    public static Results medir_tiempo(Callable func,int sampleSize,String funcionName){
        long inicio = System.nanoTime();
        try {
            long fin = System.nanoTime();
            System.out.println("Tiempo transcurrido: " + 
                                ((fin - inicio)/1_000_000_000.0) 
                                + " segundos ");
            Results result = new Results();
            return result;
        } catch (Exception e) {
           throw new RuntimeException("Error midiendo tiempo");
        }
        
    }
    
}
