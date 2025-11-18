import java.time.LocalTime;

public class RelojDigital {
    public static void DibujarHorizontal(int num) {
        for (int i = 0; i <= num; i++) {
            if (i == 0 || i == num)
                System.out.print(" ");
            else
                System.out.print("*");
        }
    }

    public static void DibujarVerticalDerecha(int num) {
        for (int i = 0; i < num; i++) {
            if (i < num - 1) {
                System.out.print(" ");
            } else
                System.out.print("*");
        }
    }

    public static void DibujarVerticalIzquierda(int num) {
        System.out.print("*");
        for (int i = 0; i < num - 1; i++) {
            System.out.print(" ");
        }
    }

    public static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void main(String[] args) throws Exception {
        try {
            System.out.println("         **********************************************");
            System.out.println("         ********** R E L O J  D I G I T A L **********");
            System.out.println("         **********************************************");
            LocalTime ahora = LocalTime.now(); 
            int hora = ahora.getHour();
            int minuto = ahora.getMinute();
            int segundo = ahora.getSecond();
            int hora1 = hora / 10;
            int hora2 = hora % 10;
            int minuto1 = minuto / 10;
            int minuto2 = minuto % 10;
            int segundo1 = segundo / 10;
            int segundo2 = segundo % 10;


            for (int linea = 0; linea < 7; linea++) { // 7 líneas de altura
                for (int digito = 0; digito <=4 ; digito++) { // Cada dígito a mostrar
                    // 1. Configurar booleanos según el dígito actual
                    boolean superior = false;
                    boolean superiorDerecha = false;
                    boolean superiorIzquierda = false;
                    boolean central = false;
                    boolean inferiorIzquierda = false;
                    boolean inferiorDerecha = false;
                    boolean inferior = false;
                    switch (hora1) {
                        case 0:
                            superior = true;
                            superiorDerecha = true;
                            superiorIzquierda = true;
                            inferiorIzquierda = true;
                            inferiorDerecha = true;
                            inferior = true;
                            central = false;
                            break;
                        case 1:
                            superior = false;
                            superiorDerecha = true;
                            superiorIzquierda = false;
                            inferiorIzquierda = false;
                            inferiorDerecha = true;
                            inferior = false;
                            central = false;
                            break;
                        case 2:
                            superior = true;
                            superiorDerecha = true;
                            superiorIzquierda = false;
                            inferiorIzquierda = true;
                            inferiorDerecha = false;
                            inferior = true;
                            central = true;
                            break;
                        case 3:
                            superior = true;
                            superiorDerecha = true;
                            superiorIzquierda = false;
                            inferiorIzquierda = false;
                            inferiorDerecha = true;
                            inferior = true;
                            central = true;
                            break;
                        case 4:
                            superior = false;
                            superiorDerecha = true;
                            superiorIzquierda = true;
                            inferiorIzquierda = false;
                            inferiorDerecha = true;
                            inferior = false;
                            central = true;
                            break;
                        case 5:
                            superior = true;
                            superiorDerecha = false;
                            superiorIzquierda = true;
                            inferiorIzquierda = false;
                            inferiorDerecha = true;
                            inferior = true;
                            central = true;
                            break;
                        case 6:
                            superior = true;
                            superiorDerecha = false;
                            superiorIzquierda = true;
                            inferiorIzquierda = true;
                            inferiorDerecha = true;
                            inferior = true;
                            central = true;
                            break;
                        case 7:
                            superior = true;
                            superiorDerecha = true;
                            superiorIzquierda = false;
                            inferiorIzquierda = false;
                            inferiorDerecha = true;
                            inferior = false;
                            central = false;
                            break;
                        case 8:
                            superior = true;
                            superiorDerecha = true;
                            superiorIzquierda = true;
                            inferiorIzquierda = true;
                            inferiorDerecha = true;
                            inferior = true;
                            central = true;
                            break;
                        case 9:
                            superior = true;
                            superiorDerecha = true;
                            superiorIzquierda = true;
                            inferiorIzquierda = false;
                            inferiorDerecha = true;
                            inferior = true;
                            central = true;
                            break;
                        default:
                            break;
                    }
                    // 2. Pintar SOLO la línea actual de ese dígito
                    switch (linea) {
                        case 0:
                            if (superior)
                                DibujarHorizontal(4);
                            else
                                System.out.print("     ");
                            break;
                        case 1, 2:
                            if (superiorIzquierda && !superiorDerecha) {
                                DibujarVerticalIzquierda(5);
                            } else if (!superiorIzquierda && superiorDerecha) {
                                DibujarVerticalDerecha(5);
                            } else if (superiorIzquierda && superiorDerecha) {
                                System.out.print("*");
                                DibujarVerticalDerecha(4);
                            }
                            break;
                        case 3:
                            if (central)
                                DibujarHorizontal(4);
                            else
                                System.out.print("     ");
                            break;
                        case 4, 5:
                            if (inferiorIzquierda && !inferiorDerecha) {
                                DibujarVerticalIzquierda(5);
                            } else if (!inferiorIzquierda && inferiorDerecha) {
                                DibujarVerticalDerecha(5);
                            } else if (inferiorIzquierda && inferiorDerecha) {
                                System.out.print("*");
                                DibujarVerticalDerecha(4);
                            }
                            break;
                        case 6:
                            if (inferior)
                                DibujarHorizontal(4);
                            else
                                System.out.print("     ");
                            break;
                        default:
                            break;
                    }
                    // 3. Añadir espacios de separación
                    System.out.print("  ");
                }
                System.out.println(); // Salto de línea al completar una fila
            }
            System.out.println("         **********************************************");

        } catch (NumberFormatException e) {
            limpiarPantalla();
            System.out.println("Error, entrada no válida");
        } catch (Exception e) {
            limpiarPantalla();
            System.out.println("Error inesperado");
        }
    }
}
