import java.util.Scanner;
import java.util.Stack;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<String> pila = new Stack<>();
        Metodos m = new Metodos();

        boolean encontrado = false;

        while (!encontrado){
            System.out.println("Ingrese el numero o caracter a buscar en la pila: ");
            String buscar = sc.nextLine();

            if (pila.isEmpty()){
                System.out.println("La pila esta vacia, por favor ingrese elementos a la pila.");
                pila = m.CrearPila(pila);
            }else {
                int posicion = m.BuscarElemento(pila, buscar);
                if (posicion != -1){
                    System.out.println("El elemento " + buscar + " se encuentra en la posicion " + posicion + " de la pila.");
                    encontrado = true;
                }else{
                    System.out.println("No se encontro el valor, intente nuevamente.");
                }
            }
            System.out.println("Proceso terminado");
        }
    }
}
