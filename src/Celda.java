public class Celda {
    int fila,columna;
    Celda padre; //Para construir el caminio final
    int distancia;
   
    public Celda(int fila, int columna, Celda padre, int distancia) {
        this.fila = fila;
        this.columna = columna;
        this.padre = padre;
        this.distancia = distancia;
    }

    public Celda(int fila, int columna, int distancia) {
        this.fila = fila;
        this.columna = columna;
        this.distancia = distancia;
    }
////////////////////////
/// Getter & Setter
/// ///////////////////
    public int getFila() {
        return fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public int getColumna() {
        return columna;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public Celda getPadre() {
        return padre;
    }

    public void setPadre(Celda padre) {
        this.padre = padre;
    }

    public int getDistancia() {
        return distancia;
    }

    public void setDistancia(int distancia) {
        this.distancia = distancia;
    } 

    // Método para imprimir la celda fácilmente 
    @Override
    public String toString() {
        return "(" + fila + ", " + columna + ")";
    }
    




    
}//Celda
