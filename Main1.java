import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // cajas para informacion 
        String nombre = "";
        double sueldo = 0;
        String telefono = "";

        int seleccion = 0;

        while (seleccion != 5) {
            System.out.println("--- MENU ---");
            System.out.println("1. Crear usuario");
            System.out.println("2. Ver usuario");
            System.out.println("3. Editar usuario");
            System.out.println("4. Borrar usuario");
            System.out.println("5. Terminar");
            System.out.print("Escribe un numero: ");
            seleccion = teclado.nextInt();
            teclado.nextLine(); 
            //  creacion del usuario
            if (seleccion == 1) {
                System.out.println("--- DATOS DEL USUARIO ---");
                
                System.out.print("Digitar nombre: ");
                nombre = teclado.nextLine();

                System.out.print("Digitar sueldo: ");
                sueldo = teclado.nextDouble();
                teclado.nextLine();

                System.out.print("Digitar telefono: ");
                telefono = teclado.nextLine();

                System.out.println("Guardado correctamente.");

            // ver datos del usuario
            } else if (seleccion == 2) {
                System.out.println("--- VER USUARIO ---");
                
                
                if (nombre.equals("")) {
                    System.out.println("No hay ningun usuario guardado.");
                } else {
                    System.out.println("Nombre: " + nombre);
                    System.out.println("Sueldo: " + sueldo);
                    System.out.println("Telefono: " + telefono);
                }

            // editar datos de usuario
            } else if (seleccion == 3) {
                System.out.println("--- EDITAR USUARIO ---");
                
                if (nombre.equals("")) {
                    System.out.println("No hay nadie para editar.");
                } else {
                    System.out.println("digitar nuevo nombre de usuario: ");
                    nombre = teclado.nextLine();
                    System.out.print("Digitar nuevo sueldo: ");
                    sueldo = teclado.nextDouble();
                    teclado.nextLine();

                    System.out.print("Digitar nuevo telefono: ");
                    telefono = teclado.nextLine();

                    System.out.println("Datos actualizados.");
                }
            // borrar datos de usuario
            } else if (seleccion == 4) {
                System.out.println("--- BORRAR USUARIO ---");
                // para borrar los datos de las cajas las vuelvo a poner vacia o en 0
                nombre = "";
                sueldo = 0;
                telefono = "";
                System.out.println("Usuario borrado.");
            // terminar
            } else if (seleccion == 5) {
                System.out.println("\nPrograma terminado.");
            }
        }
        teclado.close();
    }
}