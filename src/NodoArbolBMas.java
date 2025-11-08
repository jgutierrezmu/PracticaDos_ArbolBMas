import java.util.ArrayList;
import java.util.List;

public class NodoArbolBMas {

    //Atributos.
    private boolean esHoja;
    private List<Integer> llaves;
    private List<NodoArbolBMas> hijos; //Vacía si es una hoja.
    private List<String> datos; //Debe ser null si es un nodo interno.
    private NodoArbolBMas siguiente; //Enlace. (Debe ser null si es un nodo interno.)

    //Métodos.
    //Constructor. Se modifica para que el nodo sea capaz de almacenar los datos.
    public NodoArbolBMas(boolean esHoja) {
        this.esHoja = esHoja;
        this.llaves = new ArrayList<>();
        this.hijos = new ArrayList<>();
        if (esHoja) {
            this.datos = new ArrayList<>();
            this.siguiente = null;
        } else {
            this.datos = null;
            this.siguiente = null; //Los nodos internos nunca usan este campo.
        }
    }

    //Getters.
    public boolean esHoja() {
        return esHoja;
    }
    public List<Integer> getLlaves() {
        return llaves;
    }
    public List<NodoArbolBMas> getHijos() {
        return hijos;
    }
    public List<String> getDatos() {
        return datos;
    }
    public NodoArbolBMas getSiguiente() {
        return siguiente;
    }

    //Setters.
    public void setLlaves(List<Integer> llaves) {
        this.llaves = llaves;
    }
    public void setHijos(List<NodoArbolBMas> hijos) {
        this.hijos = hijos;
    }
    public void setDatos(List<String> datos) {
        this.datos = datos;
    }
    public void setSiguiente(NodoArbolBMas siguiente) {
        this.siguiente = siguiente;
    }
}
