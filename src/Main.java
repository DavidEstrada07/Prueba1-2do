import java.util.Scanner;

public class Main {

    public static Scanner sc = new Scanner(System.in);
    public static Analizador analizador = new Analizador();

    public static void main(String[] args) {

        String dir;
        String texto;
        boolean valido;

        do {
            System.out.println("Ingrese la ruta del directorio:");
            dir = sc.nextLine();

            valido = analizador.setMyFile(dir);

        } while (!valido);

        System.out.println("\nIngrese el texto que desea buscar:");
        texto = sc.nextLine();

        analizador.contarArchivos();

        System.out.println("\nBUSQUEDA DE ARCHIVOS");
        analizador.buscarArchivo(texto);
    }
}