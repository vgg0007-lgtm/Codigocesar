
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class AppCaracter {

    public static void main(String[] args) throws Exception {

        // metemos un scanner para que el usuario meta el numero que quiera desplazar
        Scanner Numero = new Scanner(System.in);

        System.out.println("Bienvenido a la app de codificacion de texto");

        // le pedimos al usuario que nos diga que archivo quiere codificar
        System.out.println("Dime que archivo quieres codificar?");
        String archivo = Numero.nextLine();
        File ficheroEntrada = new File(archivo);

        do {
            if (!ficheroEntrada.exists()) {
                System.out.println("Este fichero es invalido, vuelve a escribirlo: ");
                archivo = Numero.nextLine();
                ficheroEntrada = new File(archivo);
            }
        } while (!ficheroEntrada.exists());

        // ahora que numero quiere usar para codificar
        System.out.println(
                "Ahora vamos a codificar,tiene que ser entre -25 y +25");
        int moverse = Numero.nextInt();
        Numero.nextLine();

        // aqui vemos si el numero entra dentro de los limites o no
        if (moverse >= -25 && moverse <= 25) {
            System.out.println("La codificacion va a empezar ");
        } else {
            System.out.println("INCORRECTO. Tu numero tiene que estar entre -25 y +25");
        }

        System.out.println("Ahora dime el nombre del archivo de salida");
        System.out.println("Tiene que ser la ruta absoluta");
        String archivo2 = Numero.nextLine();
        File ficheroSalida = new File(archivo2);

        do {
            if (ficheroSalida.exists()) {
                System.out.println("Este fichero es invalido, vuelve a escribirlo: ");
                archivo2 = Numero.nextLine();
                ficheroSalida = new File(archivo2);

            }

        } while (ficheroSalida.exists());

        // Abrimos el archivo para leerlo
        // ALTERNATIVA: FileReader lector = new FileReader("entrada.txt");
        FileReader lector = new FileReader(ficheroEntrada);

        // Creamos el archivo de salida
        // SI NO EXISTE, LO CREA
        // ALTERNATIVA: FileWriter escritor = new FileWriter("salida.txt");
        FileWriter escritor = new FileWriter(ficheroSalida);

        // Se va leyendo del fichero CARACTER A CARACTER
        int caracterInt;

        // Cuando se alcanza EOF (End Of File), se deja de leer
        while ((caracterInt = lector.read()) != -1) {

            // Convertimos el carácter en formato int a char para poder trabajar con el

            if (caracterInt >= 33) {

                caracterInt += moverse;

            }
            char caracter = (char) caracterInt;

            /*
             * /*
             * Escribimos en el fichero de salida.
             * Se recomienda (si es posible) no almacenar todo el
             * contenido del fichero en un String, ya que desconocemos
             * su tamaño (puede ser de mucho tamaño)
             */

            escritor.write(caracter);
        }

        // Cerramos los archivos
        // MUY IMPORTANTE!!!!!!!
        lector.close();
        escritor.close();
        Numero.close();
        System.out.println();
        System.out.println("-------------------------------------------");
        System.out.println("------------ ARCHIVO PROCESADO ------------");
        System.out.println("-------------------------------------------");

    }
}
