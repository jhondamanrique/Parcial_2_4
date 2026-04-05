
import java.util.Scanner;
import java.util.Stack;

public class Metodos {
    Scanner sc = new Scanner(System.in);

    public Stack<String> CrearPila(Stack<String> P){
        boolean seguir = true;
        while(seguir){
            System.out.println("Ingrese el caracter o numero a agregar a la pila: ");
            String dato = sc.nextLine();
            P.push(dato);
            System.out.println("Desea agregar otro elemento a la pila? (s/n)");
            String respuesta = sc.nextLine();

            if (respuesta.equalsIgnoreCase("n")) {
                seguir = false;
            }
        }
        return P;
    }

    public int BuscarElemento(Stack<String> P, String buscar){
        Stack<String> aux = new Stack<>();
        int posicion = 1;
        int encontrado = -1;

        while (!P.isEmpty()){
            String valor = P.pop();
            if (valor.equals(buscar) && encontrado == -1){
                encontrado = posicion;
            }
            aux.push(valor);
            posicion++;
        }
        // Restaurar la pila original
        while (!aux.isEmpty()){
            P.push(aux.pop());
        }
        return encontrado;
    }

}
