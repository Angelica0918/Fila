import java.util.ArrayDeque;
import java.util.Queue;

public class App {
    public static void main(String[] args) throws Exception {
        Queue<String> documentos= new ArrayDeque<>();
        documentos.offer("Documento1");
        documentos.offer("Documento2");
        documentos.offer("Documento3");

        System.out.println("Fila inicial de documentos: ");
        for (String a : documentos) {
            System.out.println(a);
        }
        System.out.println("Atiende primero: ");
        System.out.println(documentos.poll());
       
        System.out.println("Fila de documentos: ");
        for (String a : documentos) {
            System.out.println(a);
        }

        documentos.offer("Documento4");

        System.out.println("Fila final de documentos: ");
        for (String a : documentos) {
            System.out.println(a);
        }
         
    }
}



