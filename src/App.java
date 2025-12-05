import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class App {
    public static void main(String[] args) throws Exception {
        char[][] laberinto = {
            {'S', '0', 'X', '0', 'X'},
            {'0', '0', '0', '0', 'X'},
            {'X', 'X', '0', 'X', '0'},
            {'X', 'X', 'X', 'X', '0'},
            {'X', '0', '0', '0', '0'},
            {'X', 'X', 'X', 'X', 'E'}
        };

        LaberintoSolver solver=new LaberintoSolver();
        List<Celda> solucion= solver.encuentraSolucion(laberinto);
        
        imprimeSolucion(solucion);


    }//main

    private static void imprimeSolucion(List<Celda> solucion) {
       

        if (solucion==null) {
            System.out.println("No hay solución.");
            return;
        }//if

          Collections.reverse(solucion);
   
        for (int i = 0; i < solucion.size(); i++) {
            System.out.print(solucion.get(i));
            if (i < solucion.size() - 1) {
                System.out.print(" ---- ");
            }
        }
        System.out.println();
    }
}//App
