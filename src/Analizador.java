import java.io.File;

public class Analizador {

    private File file = null;

    private int txt = 0;
    private int java = 0;
    private int pdf = 0;
    private int otros = 0;

    public boolean setMyFile(String dir) {
        file = new File(dir);

        if (!file.exists()) {
            System.out.println("La ruta no existe.");
            return false;
        }

        if (!file.isDirectory()) {
            System.out.println("La ruta no corresponde a un directorio.");
            return false;
        }

        return true;
    }

    public void contarArchivos() {

        txt = 0;
        java = 0;
        pdf = 0;
        otros = 0;

        contar(file);

        System.out.println("\n===== CONTEO DE ARCHIVOS =====");
        System.out.println("TXT: " + txt + " archivos");
        System.out.println("JAVA: " + java + " archivos");
        System.out.println("PDF: " + pdf + " archivos");
        System.out.println("OTROS: " + otros + " archivos");
    }

    private void contar(File f) {

        if (f.isDirectory()) {

            File[] archivos = f.listFiles();

            if (archivos != null) {

                for (File child : archivos) {

                    if (child.isDirectory()) {
                        contar(child);
                    } else {
                        contarTipo(child);
                    }
                }
            }
        }
    }

    private void contarTipo(File f) {

        String nombre = f.getName().toLowerCase();

        if (nombre.endsWith(".txt")) {
            txt++;
        } else if (nombre.endsWith(".java")) {
            java++;
        } else if (nombre.endsWith(".pdf")) {
            pdf++;
        } else {
            otros++;
        }
    }

    private boolean buscar(File f, String texto) {

        boolean encontrado = false;

        if (f.isDirectory()) {

            File[] archivos = f.listFiles();

            if (archivos != null) {

                for (File child : archivos) {

                    if (child.isDirectory()) {

                        if (buscar(child, texto)) {
                            encontrado = true;
                        }

                    } else {

                        if (child.getName().toLowerCase().contains(texto)) {
                            System.out.println(child.getAbsolutePath());
                            encontrado = true;
                        }
                    }
                }
            }
        }

        return encontrado;
    }

    public void buscarArchivo(String texto) {

        boolean encontrado = buscar(file, texto.toLowerCase());

        if (!encontrado) {
            System.out.println("No se encontraron archivos que coincidan con los criterios.");
        }
    }
}