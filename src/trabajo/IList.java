package trabajo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



import trabajo.ListException;
import java.util.Iterator;


import java.util.Iterator;

public interface IList<T> {
     
    public void append(T o) throws ListException;
     
    public void insert(T o, int i) throws ListException;
 
    public T get(int i) throws ListException;
     
    public T remove(int i) throws ListException;
         
    public boolean empty();     

    public int size();
     
    public Iterator<T> iterator();
}

