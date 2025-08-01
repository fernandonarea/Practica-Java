import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        //scanner para que el usuario ingrese valores por tecaldo
        Scanner scanner = new Scanner(System.in);

        //Definicion de la palabra a adivinar, numero de intentos maximos, intentos que lleva el usuario
        // y un booleano para verificar que se adivinó la palabra
        String palabraSecreta = "inteligencia";
        int intentosMaximos = 10;
        int intentos = 0;
        boolean palabraAdivinada = false;


        //array de tipo char para ir almacenando las letras
        char[] letrasAdivinadas = new char[palabraSecreta.length()];

        //Ciclo for para poner guiones bajos segun el tamaño de la palabra a adivinar
        for(int i = 0 ; i < letrasAdivinadas.length ; i++){
            letrasAdivinadas[i] = '_';
        }

        //bucle para 
        while(!palabraAdivinada && intentos < intentosMaximos){
            System.out.println("Palabra a adivinar: " + String.valueOf(letrasAdivinadas) + " (" + palabraSecreta.length() + " letras)");
            System.out.println("Introduce una letra");
            char letra = Character.toLowerCase(scanner.next().charAt(0));
            
            boolean letraCorrecta = false;
            
            for(int i = 0; i <palabraSecreta.length(); i++){
                if(palabraSecreta.charAt(i) == letra){
                    letrasAdivinadas[i] = letra;
                    letraCorrecta = true;
                }
            }

            if(!letraCorrecta){
                intentos++;
                System.out.println("Letra incorrecta, te quedan: " + (intentosMaximos - intentos) + " intentos");
            }

            if(String.valueOf(letrasAdivinadas).equals(palabraSecreta)){
                palabraAdivinada = true;
                System.out.println("Felicidades haz adivinado la palabra secreta: " + palabraSecreta);
            }
        }

        if(!palabraAdivinada){
            System.out.println("Te haz quedado sin intentos");
        }

        scanner.close();

    }
}

