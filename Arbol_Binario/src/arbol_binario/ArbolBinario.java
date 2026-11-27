
package arbol_binario;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArbolBinario<T> {
    private NodoArbolBinario<T> raiz;
    private int nElementos;
    
    public ArbolBinario() {
        this.raiz = null;
        this.nElementos = 0;
    }
    
    public ArbolBinario(T datoRaiz) {
        this.raiz = new NodoArbolBinario<>(datoRaiz);
        this.nElementos = 1;
    }
    
    public ArbolBinario(T datoRaiz, ArbolBinario<T> arbolIzq, ArbolBinario<T> arbolDer) {
        this.raiz = new NodoArbolBinario<>(datoRaiz);
        int total = 1;

        if (arbolIzq != null && !arbolIzq.empty()) {
            this.raiz.hijoIzq = arbolIzq.raiz;
            total += arbolIzq.nElementos;
        }

        if (arbolDer != null && !arbolDer.empty()) {
            this.raiz.hijoDer = arbolDer.raiz;
            total += arbolDer.nElementos;
        }

        this.nElementos = total;
    }
    
    public T getRootData() {
        if (raiz == null) {
            return null;
        }
        return raiz.dato;
    }
    
    public int getHeight() {
        return calcularAltura(raiz);
    }

    private int calcularAltura(NodoArbolBinario<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        int altIzq = calcularAltura(nodo.hijoIzq);
        int altDer = calcularAltura(nodo.hijoDer);
        return 1 + Math.max(altIzq, altDer);
    }
    
    public int getNumberNodes() {
        return nElementos;
    }
    
    public boolean empty() {
        return raiz == null;
    }
    
    public void clear() {
        raiz = null;
        nElementos = 0;
    }
    
    private void enOrden(NodoArbolBinario<T> nodo, List<T> recorrido) {
        if (nodo != null) {
            enOrden(nodo.hijoIzq, recorrido);
            procesa(nodo.dato, recorrido);
            enOrden(nodo.hijoDer, recorrido);
        }
    }
    
    private void preorden(NodoArbolBinario<T> nodo, List<T> recorrido) {
        if (nodo != null) {
            procesa(nodo.dato, recorrido);
            preorden(nodo.hijoIzq, recorrido);
            preorden(nodo.hijoDer, recorrido);
        }
    }
    
    private void postorden(NodoArbolBinario<T> nodo, List<T> recorrido) {
        if (nodo != null) {
            postorden(nodo.hijoIzq, recorrido);
            postorden(nodo.hijoDer, recorrido);
            procesa(nodo.dato, recorrido);
        }
    }

    private void procesa(T dato, List<T> recorrido) {
        recorrido.add(dato);
    }

    public Iterator<T> getInOrderIterator() {
        List<T> elementos = new ArrayList<>();
        enOrden(raiz, elementos);
        return elementos.iterator();
    }

    public Iterator<T> getPreOrderIterator() {
        List<T> elementos = new ArrayList<>();
        preorden(raiz, elementos);
        return elementos.iterator();
    }

    public Iterator<T> getPostOrderIterator() {
        List<T> elementos = new ArrayList<>();
        postorden(raiz, elementos);
        return elementos.iterator();
    }
}