

package arbol_binario;

import java.util.Iterator;

public class ArbolGenealogico {

    public static void main(String[] args) {
        
        Familiar abueloPaterno = new Familiar("Jose Torres", 78, "Agricultor", true, "Navojoa, Sonora");
        Familiar abuelaPaterna = new Familiar("Maria Caupicio", 74, "Hogar", false, "Alamos, Sonora");
        ArbolBinario<Familiar> arbolAbueloP = new ArbolBinario<>(abueloPaterno);
        ArbolBinario<Familiar> arbolAbuelaP = new ArbolBinario<>(abuelaPaterna);

        Familiar padre = new Familiar("Carlos Torres", 56, "Tecnico", false, "Navojoa, Sonora");
        ArbolBinario<Familiar> arbolPadre = new ArbolBinario<>(padre, arbolAbueloP, arbolAbuelaP);

        
        Familiar abueloMaterno = new Familiar("Luis Lopez", 80, "Comerciante", true, "Huatabampo, Sonora");
        Familiar abuelaMaterna = new Familiar("Elena Ruiz", 76, "Docente", false, "Navojoa, Sonora");
        ArbolBinario<Familiar> arbolAbueloM = new ArbolBinario<>(abueloMaterno);
        ArbolBinario<Familiar> arbolAbuelaM = new ArbolBinario<>(abuelaMaterna);

        Familiar madre = new Familiar("Ana Lopez", 54, "Enfermera", false, "Navojoa, Sonora");
        ArbolBinario<Familiar> arbolMadre = new ArbolBinario<>(madre, arbolAbueloM, arbolAbuelaM);

        
        Familiar yo = new Familiar("Daniel Torres", 34, "Analista de TI", false, "Navojoa, Sonora");
        ArbolBinario<Familiar> arbolGenealogico = new ArbolBinario<>(yo, arbolPadre, arbolMadre);

        System.out.println("Esta vacio?: " + arbolGenealogico.empty());
        System.out.println("Numero de nodos: " + arbolGenealogico.getNumberNodes());
        System.out.println("Altura del arbol: " + arbolGenealogico.getHeight());
        System.out.println("Raiz: " + arbolGenealogico.getRootData());

        System.out.println("\n--- RECORRIDO EN PREORDEN ---");
        imprimirRecorrido(arbolGenealogico.getPreOrderIterator());

        System.out.println("\n--- RECORRIDO EN POSTORDEN ---");
        imprimirRecorrido(arbolGenealogico.getPostOrderIterator());

        arbolGenealogico.clear();
        System.out.println("\nDespues de clear() -> Esta vacio?: " + arbolGenealogico.empty()
                + " | Nodos: " + arbolGenealogico.getNumberNodes());
    }

    private static <T> void imprimirRecorrido(Iterator<T> it) {
        while (it.hasNext()) {
            System.out.println("  -> " + it.next());
        }
    }
}
