

/* Clase principal que resuelve el laberinto */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LaberintoSolver {

    //Creo las constantes
    public static final char INICIO='S';
    public static final char META='E';
    public static final char MURO='X';
    public static final char LIBRE='0';

    public List<Celda> encuentraSolucion(char[][] laberinto){
        // Vamos a suponer que no es cuadrado
        int dimensionFila=laberinto.length;
        int dimensionColumna=laberinto[0].length;

        // 1º Encontrar la coordenada de inicio. 
        int inicioFila=-1,incioColumna=-1;
        for (int i = 0; i < dimensionFila; i++) {
            for (int j = 0; j < dimensionColumna; j++) {
                    if(laberinto[i][j]==INICIO){
                        inicioFila=i;
                        incioColumna=j;
                    }//if

            }//2
      
        }//1

        if(inicioFila==-1) return null; //Esto es por si el usuario es un "necio" por decirlo de manera suave
        
        //guardamos la celda
        Celda celdaInicio=new Celda(inicioFila, incioColumna, null, 0);

        return busquedaAnchura(laberinto, celdaInicio);

    }//encuentraSolucion



    private List<Celda> busquedaAnchura(char[][] laberinto, Celda celdaInicio) {
        // Vamos a suponer que no es cuadrado
        int dimensionFila=laberinto.length;
        int dimensionColumna=laberinto[0].length;
        //Variables
        Queue<Celda> abiertos=new LinkedList<>();
        boolean[][] cerrados= new boolean[dimensionFila][dimensionColumna];
        // Movimientos
        int[] movimientoFila={-1,1,0,0};
        int[] movimientoColumna={0,0,-1,1};

        abiertos.add(celdaInicio);
        cerrados[celdaInicio.fila][celdaInicio.columna]=true;//Lo hemos visitado

        while (!abiertos.isEmpty()) {
            //Cogemos el primero
            Celda actual=abiertos.poll();

            if(esMeta(actual, laberinto)){
                System.out.println("¡Hemos llegado al final! Y eres feo! ");
                return trazaSolucion(actual);
            }//EsMeta

            //Expandimos los nodos
            for (int i = 0; i < 4; i++) {//posibles movimientos
                int siguienteFila=actual.fila+movimientoFila[i];
                int siguienteColumna=actual.columna+movimientoColumna[i];

                if(esValido(laberinto,siguienteFila, siguienteColumna,dimensionFila, dimensionColumna, cerrados)){
                    //lo metemos en cerrados
                    cerrados[siguienteFila][siguienteColumna]=true;
                    Celda hijoActual=new Celda(siguienteFila, siguienteColumna, actual, actual.distancia+1);
                    abiertos.add(hijoActual);
                }//if

            }//for

        }//while
        System.out.println("no hemos encontrado solución!!!!!");
        return null;


    }//busquedaAnchura

    private boolean esValido(char[][] laberinto, int siguienteFila, int siguienteColumna, int dimensionFila, int dimensionColumna, boolean[][] cerrados) {

            //Vemos los límites
            if(siguienteColumna<0 || siguienteFila<0 || siguienteColumna>=dimensionColumna || siguienteFila>=dimensionFila) return false;

            if(cerrados[siguienteFila][siguienteColumna]) return false;

            if(laberinto[siguienteFila][siguienteColumna]==MURO) return false;

            return true;
            
    }//esValido



    private List<Celda> trazaSolucion(Celda actual) {
        List<Celda> solucion=new ArrayList<>();
        Celda aux=actual;
        while (aux!=null) {
            solucion.add(aux);
            aux=aux.padre;
        }//while
        return solucion;

    }//trazaSolucion



    /////////////////////////////////
    private boolean esMeta(Celda actual, char[][] laberinto) {

        return laberinto[actual.fila][actual.columna]==META;
    }//es meta
    





}///LaberintoSolver 
