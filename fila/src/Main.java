import java.util.ArrayList;
import java.util.List;

public  class Main {
    public static void main (String args[]){
        List<String> colaimpresion = new ArrayList<>();

        //Agregar los Documentos de la lista
        colaimpresion.add("Documento1.pdf");
        colaimpresion.add("Documento2.pdf");
        colaimpresion.add("Documento3.pdf");
        System.out.println("La cola de impresion es: " + colaimpresion);


        //Empieza con el documento 1
        colaimpresion.remove(0);
        System.out.println("Se ha impreso el Documento1.pdf" + colaimpresion);

        //Agrega otro documento
        colaimpresion.add("Documento4.pdf");
        System.out.println("Se ha agregado el Documento4.pdf" + colaimpresion);
    }
}