package trabajo;


import trabajo.Elmainwe;
import trabajo.ListException;
import java.util.Iterator;
import static org.junit.jupiter.api.Assertions.assertEquals;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author avitm
 */
  
public class elmain {

    public static void main(String[] args) {
        elmain test = new elmain();

      
        test.testIntegerExamples();

       
        test.testStringExamples();
    }

    public void testIntegerExamples() {
        try {
            IList<Integer> intList = new Elmainwe<>(Integer.class, 5);
            System.out.println("agregar");
            intList.append(0);
            intList.append(1);
            intList.append(2);
            intList.append(3);
            intList.append(4);
            System.out.println("Lista llena: " + intList);

            try { intList.append(5); } catch (ListException e) { System.out.println("Excepcion append: " + e.getMessage()); }

            System.out.println("insert ");
            IList<Integer> intList2 = new Elmainwe<>(Integer.class, 5);
            intList2.insert(0, 0); 
            intList2.insert(1, 0); 
            intList2.insert(2, 1); 
            intList2.insert(3, 3); 
            intList2.insert(4, 4); 
            System.out.println("Lista despues de insert: " + intList2);

            try { intList2.insert(5, -1); } catch (ListException e) { System.out.println("Excepcion insert: " + e.getMessage()); }
            try { intList2.insert(5, 5); } catch (ListException e) { System.out.println("Excepcion insert: " + e.getMessage()); }
            try { intList2.insert(5, 3); } catch (ListException e) { System.out.println("Excepcion insert: " + e.getMessage()); }

            System.out.println("get:");
            System.out.println("Elemento 0: " + intList.get(0));
            System.out.println("Elemento 2: " + intList.get(2));
            System.out.println("Elemento 4: " + intList.get(4));

            try { intList.get(-1); } catch (ListException e) { System.out.println("Excepcion get: " + e.getMessage()); }
            try { intList.get(5); } catch (ListException e) { System.out.println("Excepcion get: " + e.getMessage()); }

            System.out.println("remover:");
            System.out.println("Removido: " + intList.remove(0) + ", Lista: " + intList);
            System.out.println("Removido: " + intList.remove(2) + ", Lista: " + intList);
            System.out.println("Removido: " + intList.remove(2) + ", Lista: " + intList);

            try { intList.remove(-1); } catch (ListException e) { System.out.println("Excepcion remove: " + e.getMessage()); }
            try { intList.remove(3); } catch (ListException e) { System.out.println("Excepcion remove: " + e.getMessage()); }

          
            System.out.println("Vacia? " + intList.empty());
            System.out.println("Tamano: " + intList.size());

           
            Iterator<Integer> it = intList.iterator();
            while (it.hasNext()) System.out.print(it.next() + " ");
            System.out.println();

          
            System.out.println(intList);

        } catch (ListException e) {
            System.out.println("Excepcion: " + e.getMessage());
        }
    }

    public void testStringExamples() {
        try {
            IList<String> strList = new Elmainwe<>(String.class, 5);
            strList.append("Alma");
            strList.append("Bernardo");
            strList.append("Clara");
            strList.append("David");
            strList.append("Eva");
            System.out.println("Lista llena: " + strList);

            try { strList.append("Felipe"); } catch (ListException e) { System.out.println("Excepcion append: " + e.getMessage()); }

          
            IList<String> strList2 = new Elmainwe<>(String.class, 5);
            strList2.insert("Alma", 0);
            strList2.insert("Bernardo", 0);
            strList2.insert("Clara", 1);
            strList2.insert("David", 3);
            strList2.insert("Eva", 4);
            System.out.println("Lista despues de insert: " + strList2);

            try { strList2.insert("Felipe", -1); } catch (ListException e) { System.out.println("Excepcion insert: " + e.getMessage()); }
            try { strList2.insert("Felipe", 5); } catch (ListException e) { System.out.println("Excepcion insert: " + e.getMessage()); }
            try { strList2.insert("Felipe", 3); } catch (ListException e) { System.out.println("Excepcion insert: " + e.getMessage()); }

            System.out.println("Elemento 0: " + strList.get(0));
            System.out.println("Elemento 2: " + strList.get(2));
            System.out.println("Elemento 4: " + strList.get(4));

            try { strList.get(-1); } catch (ListException e) { System.out.println("Excepcion get: " + e.getMessage()); }
            try { strList.get(5); } catch (ListException e) { System.out.println("Excepcion get: " + e.getMessage()); }

            System.out.println("remover");
            System.out.println("Removido: " + strList.remove(0) + ", Lista: " + strList);
            System.out.println("Removido: " + strList.remove(2) + ", Lista: " + strList);
            System.out.println("Removido: " + strList.remove(2) + ", Lista: " + strList);

            try { strList.remove(-1); } catch (ListException e) { System.out.println("Excepcion remover: " + e.getMessage()); }
            try { strList.remove(3); } catch (ListException e) { System.out.println("Excepcion remover: " + e.getMessage()); }

            System.out.println("Vacia? " + strList.empty());
            System.out.println("Tamano: " + strList.size());

           
            Iterator<String> it = strList.iterator();
            while (it.hasNext()) System.out.print(it.next() + " ");
            System.out.println();

         
            System.out.println(strList);

        } catch (ListException e) {
            System.out.println("Excepcion: " + e.getMessage());
        }
    }
}
    
    


    
    
