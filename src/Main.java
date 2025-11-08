import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int orden = 0;
        System.out.println("----------IMPLEMENTACION DE ARBOL B+ ----------");
        System.out.println("Ordenes permitidos: 3, 4, 5, 6, 7");

        while (true) {
            System.out.print("Ingrese el orden del arbol: ");
            try {
                orden = Integer.parseInt(br.readLine());
                if (orden == 3 || orden == 4 || orden == 5 || orden == 6 || orden == 7) {
                    break;
                } else {
                    System.out.println("Orden no permitido. Debe ser uno de los siguientes: 3, 4, 5, 6, 7.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero valido.");
            }
        }

        ArbolBMas arbol = new ArbolBMas(orden);
        int opcion = 0;
        do {
            System.out.println("---------- MENU ARBOL B+ ----------");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Buscar elemento");
            System.out.println("3. Eliminar elemento");
            System.out.println("4. Recorrer siguientes N elementos");
            System.out.println("5. Imprimir arbol");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(br.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la clave (entero): ");
                    int claveInsertar = Integer.parseInt(br.readLine());
                    System.out.print("Ingrese el valor (String): ");
                    String valor = br.readLine();
                    arbol.insertar(claveInsertar, valor);
                    System.out.println("Elemento insertado correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese la clave a buscar: ");
                    int claveBuscar = Integer.parseInt(br.readLine());
                    String resultado = arbol.buscar(claveBuscar);
                    if (resultado != null) {
                        System.out.println("Elemento encontrado: " + resultado);
                    } else {
                        System.out.println("No existe esa clave en el arbol.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese la clave a eliminar: ");
                    int claveEliminar = Integer.parseInt(br.readLine());
                    arbol.eliminar(claveEliminar);
                    System.out.println("Eliminacion realizada.");
                    break;

                case 4:
                    System.out.print("Ingrese la clave inicial: ");
                    int claveInicio = Integer.parseInt(br.readLine());
                    System.out.print("Ingrese cuantos elementos desea ver: ");
                    int n = Integer.parseInt(br.readLine());
                    System.out.println("Resultados del recorrido:");
                    arbol.recorrer(claveInicio, n);
                    break;

                case 5:
                    System.out.println("---------- ARBOL B+ ----------");
                    arbol.imprimirArbol();
                    break;

                case 6:
                    System.out.println("Gracias por usar el programa!");
                    System.out.println("Desarrollado por: Arturo Gutierrez - 2025");

                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        } while (opcion != 6);
    }
}
