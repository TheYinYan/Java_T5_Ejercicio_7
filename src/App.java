public class App {
    public static void main(String[] args) throws Exception {
        final int _NUMBERSECRET = 8888;

        int num = 0;
        int numInt = 4;
        int aux = numInt;
        boolean acertado = false;

        do {
            try {
                num = Integer.parseInt(System.console().readLine("Introduzca numero De la Caja: "));
            
                if (num == _NUMBERSECRET) {
                    System.out.println("La caja fuerte se ha abierto satisfactoriamente");
                    acertado = true;
                } else {
                    System.out.println("Lo siento, esa no es la combinación");
                }
                aux--;
            } catch (NumberFormatException e) {
                System.out.println("Inserte un numero entero");
            } catch (Exception e) {
                System.out.println("Error Inesperado, intentelo de nuevo");
            }
        } while ((!acertado) && (aux > 0));
        if (!acertado) {
            System.out.printf("Lo siento, ha agotado los %d de intentos", numInt);
        }

    }
}
