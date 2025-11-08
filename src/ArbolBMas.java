import java.util.ArrayList;

public class ArbolBMas {

    //Atributos.
    private final int orden;
    private NodoArbolBMas raiz;

    //Métodos.
    //Constructor.
    public ArbolBMas(int orden) {
        this.orden = orden;
        raiz = new NodoArbolBMas(true); // Una raíz hoja al inicio
    }

    //Inserción de una llave y dato en el árbol B+.
    public void insertar(int llave, String valor) {
        if (this.raiz.getLlaves().size() == orden - 1) {
            NodoArbolBMas nuevaRaiz = new NodoArbolBMas(false);
            nuevaRaiz.getHijos().add(this.raiz);
            dividirHijo(nuevaRaiz, 0);
            this.raiz = nuevaRaiz;
        }
        insertarNoLleno(this.raiz, llave, valor);
    }

    //Inserción privada de una llave en un nodo que no está lleno.
    //Si el nodo no es una hoja, la inserción de una nueva llave puede implicar la división de uno de sus hijos.
    private void insertarNoLleno(NodoArbolBMas nodo, int llave, String valor) {
        int i = nodo.getLlaves().size() - 1;
        if (nodo.esHoja()) {
            while (i >= 0 && llave < nodo.getLlaves().get(i)) {
                i--;
            }
            int pos = i + 1;
            nodo.getLlaves().add(pos, llave);
            nodo.getDatos().add(pos, valor);
        }
        else {
            while (i >= 0 && llave < nodo.getLlaves().get(i)) {
                i--;
            }
            i++;
            NodoArbolBMas hijo = nodo.getHijos().get(i);
            if (hijo.getLlaves().size() == orden - 1) {
                dividirHijo(nodo, i);
                if (llave >= nodo.getLlaves().get(i)) {
                    i++;
                }
            }
            insertarNoLleno(nodo.getHijos().get(i), llave, valor);
        }
    }

    //Dividir un nodo que está lleno (versión correcta para B+).
    private void dividirHijo(NodoArbolBMas padre, int indice) {
        NodoArbolBMas nodoLleno = padre.getHijos().get(indice);
        NodoArbolBMas nuevoNodo = new NodoArbolBMas(nodoLleno.esHoja());
        int mitad = orden / 2;
        if (nodoLleno.esHoja()) {
            nuevoNodo.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(mitad, nodoLleno.getLlaves().size())));
            nuevoNodo.setDatos(new ArrayList<>(nodoLleno.getDatos().subList(mitad, nodoLleno.getDatos().size())));
            nodoLleno.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(0, mitad)));
            nodoLleno.setDatos(new ArrayList<>(nodoLleno.getDatos().subList(0, mitad)));
            nuevoNodo.setSiguiente(nodoLleno.getSiguiente());
            nodoLleno.setSiguiente(nuevoNodo);
            int llaveMedia = nuevoNodo.getLlaves().get(0);
            padre.getLlaves().add(indice, llaveMedia);
            padre.getHijos().add(indice + 1, nuevoNodo);
        } else {
            int claveMedia = nodoLleno.getLlaves().get(mitad);
            nuevoNodo.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(mitad + 1, nodoLleno.getLlaves().size())));
            nodoLleno.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(0, mitad)));
            nuevoNodo.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(mitad + 1, nodoLleno.getHijos().size())));
            nodoLleno.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(0, mitad + 1)));
            padre.getLlaves().add(indice, claveMedia);
            padre.getHijos().add(indice + 1, nuevoNodo);
        }
    }

    //Impresión del árbol como parte de la interfaz pública del árbol.
    public void imprimirArbol() {
        imprimirNodo(raiz, "", true);
    }

    //Impresión recursiva privada de los nodos a partir de uno inicial.
    private void imprimirNodo(NodoArbolBMas nodo, String indentacion, boolean esUltimo) {
        System.out.println(indentacion + "+- " +
                (nodo.esHoja() ? "Hoja" : "Interno") +
                " Nodo: " + nodo.getLlaves() +
                (nodo.esHoja() ? "  (datos=" + nodo.getDatos() + ")" : ""));
        indentacion += esUltimo ? "   " : "|  ";
        for(int i = 0; i < nodo.getHijos().size(); i++) {
            imprimirNodo(nodo.getHijos().get(i), indentacion, i == (nodo.getHijos().size() - 1));
        }
    }

    //Búsqueda de un nodo como parte de la interfaz pública del árbol.
    public String buscar(int llave) {
        return buscarNodo(raiz, llave);
    }

    //Búsqueda recursiva privada de un nodo a partir de uno inicial.
    private String buscarNodo(NodoArbolBMas nodo, int llave) {
        int i = 0;
        while (i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) {
            i++;
        }
        if (nodo.esHoja()) {
            if (i < nodo.getLlaves().size() && nodo.getLlaves().get(i) == llave) {
                return nodo.getDatos().get(i);
            }
            return null;
        }
        else {
            return buscarNodo(nodo.getHijos().get(i), llave);
        }
    }

    //Recorrido por rango. Muestra los datos correspondientes al rango recuperado.
    public void recorrer(int claveInicio, int n) {
        NodoArbolBMas hoja = localizarHoja(raiz, claveInicio);
        if (hoja == null) return;
        int i = 0;
        while (i < hoja.getLlaves().size() && hoja.getLlaves().get(i) < claveInicio) i++;
        int cont = 0;
        while (hoja != null && cont < n) {
            while (i < hoja.getLlaves().size() && cont < n) {
                System.out.println(hoja.getLlaves().get(i) + " = " + hoja.getDatos().get(i));
                i++;
                cont++;
            }
            hoja = hoja.getSiguiente();
            i = 0;
        }
    }

    private NodoArbolBMas localizarHoja(NodoArbolBMas nodo, int llave) {
        if (nodo.esHoja()) return nodo;
        int i = 0;
        while (i < nodo.getLlaves().size() && llave >= nodo.getLlaves().get(i)) i++;
        return localizarHoja(nodo.getHijos().get(i), llave);
    }

    //Interfaz public para eliminar un nodo
    public void eliminar(int llave) {
        eliminarNodo(raiz, llave);
    }

    //Metodo recursivo para eliminar nodo
    private void eliminarNodo(NodoArbolBMas nodo, int llave) {
        int i = 0;
        while (i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) {
            i++;
        }
        if (nodo.esHoja()) {
            if (i < nodo.getLlaves().size() && nodo.getLlaves().get(i) == llave) {
                nodo.getLlaves().remove(i);
                nodo.getDatos().remove(i);
            }
            return;
        }
        eliminarNodo(nodo.getHijos().get(i), llave);
    }

}
