package trabajo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import trabajo.IList;
import trabajo.ListException;
import java.util.Iterator;

import java.util.Iterator;

public class Elmainwe<T> implements IList<T>, Iterable<T> {
    protected int nElementos;
    private final int tamLista;
    private final T lista[];

    private class ListIterator<T> implements Iterator<T> {
        private int actual = 0;
        
        @Override
        public boolean hasNext() {
            return actual < nElementos;
        }

        @Override
        public T next() {
            return (T) lista[actual++];
        }
    }

    public Elmainwe(Class<T> tipoDato, int tamLista) {
        this.tamLista = tamLista;
        nElementos = 0;
        lista = (T[]) java.lang.reflect.Array.newInstance(tipoDato,
                                                          tamLista);     
    }

    @Override
    public void append(T o) throws ListException {
        // Si la lista esta llena, lanza una excepcion
        if (nElementos >= tamLista)
            throw new ListException("Lista llena");

        // Inserta el dato en el nElementos de la lista
        lista[nElementos] = o;
        nElementos++;
    }

    @Override
    public void insert(T o, int i) throws ListException {
       
        if (nElementos >= tamLista)
            throw new ListException("Lista llena");

       
        if(i < 0 || i > nElementos)
            throw new ListException("Indice fuera de limites");

        for(int j = nElementos; j > i; j--)
            lista[j] = lista[j - 1];

        lista[i] = o;
        nElementos++;
    }

  
    @Override
    public T get(int i) throws ListException {
     
        if (empty())
            throw new ListException("Lista vacia");

        if(i < 0 || i >= nElementos)
            throw new ListException("Indice fuera de limites");

        return lista[i];
    }

  
    @Override
    public T remove(int i) throws ListException {
        T o = get(i);

        for(int j = i; j < nElementos - 1; j++)
            lista[j] = lista[j+1];

        nElementos--;
        return o;
    }

   
    @Override
    public boolean empty() {
        return nElementos == 0;
    }   

   
    @Override
    public int size() {
        return nElementos;
    }

 
    @Override
    public Iterator<T> iterator() {
        return new ListIterator();
    }

  
    @Override
    public String toString() {
        String s = "[";

        for(int i = 0; i < nElementos; i++) {
            s += lista[i];
            if(i < nElementos - 1) s += ", ";
        }
        s += "]";
        return s;
    }
}
