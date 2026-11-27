
package arbol_binario;

public class NodoArbolBinario<T> {
    T dato;
    NodoArbolBinario<T> hijoIzq;
    NodoArbolBinario<T> hijoDer;

    public NodoArbolBinario(T dato) {
        this.dato = dato;
        this.hijoIzq = null;
        this.hijoDer = null;
    }

    public NodoArbolBinario(T dato, NodoArbolBinario<T> hijoIzq, NodoArbolBinario<T> hijoDer) {
        this.dato = dato;
        this.hijoIzq = hijoIzq;
        this.hijoDer = hijoDer;
    }
}
