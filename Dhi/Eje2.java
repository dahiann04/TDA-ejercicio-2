import java.util.ArrayDeque;
import java.util.Deque;

public class Eje2{
   
   public static void main (String[] args) throws Exception {
       Deque<String> paginasweb = new ArrayDeque<>();
   
       System.out.println("Historial de paginas web: ");
       paginasweb.push("sisa.edu.mx");
       paginasweb.push("Instagram.com");
       paginasweb.push("utez.edu.mx");

       for (String paginaweb : paginasweb){
           System.out.println(paginaweb); 
      }

      System.out.println("----------------");
      System.out.println("pagina anterior");
      String paginaEliminada = paginasweb.pop();
      System.out.println(paginaEliminada);

      System.out.println("----------------");
      System.out.println("te encuentras en la pagina: ");
      String paginaActual = paginasweb.peek();
      System.out.println(paginaActual);

      System.out.println("----------------");
      System.out.println("agrega nueva pagina web: \n faceboock.com");
      paginasweb.push("faceboock.com");

      System.out.println("----------------");
      System.out.println("Historial de paginas web: ");
      System.out.println(paginasweb);
        

    }
}