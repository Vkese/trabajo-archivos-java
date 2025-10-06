import java.io.*;  

public class TrabajoConArchivos {
    public static void main(String[] args) {
        
 
        String nombreArchivo = "mis_notas.txt";
        
      
        try (FileWriter fw = new FileWriter(nombreArchivo);
             PrintWriter pw = new PrintWriter(fw)) {
            

            pw.println("Hoy aprendí a manejar archivos de texto en Java.");
            pw.println("El uso de FileWriter y BufferedReader facilita mucho el proceso.");
            pw.println("Cierro correctamente los flujos para evitar errores de lectura/escritura.");
            
            System.out.println("Archivo creado y notas escritas correctamente.\n");
            
        } catch (IOException e) {
            System.out.println("Ocurrió un error al escribir en el archivo: " + e.getMessage());
        }
        

        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            
            System.out.println("Contenido del archivo:");
            // Leemos cada línea mientras no sea nula
            while ((linea = br.readLine()) != null) {
                // Mostramos en consola con el formato indicado
                System.out.println("Nota: " + linea);
            }
            
        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo: " + e.getMessage());
        }
    }
}

