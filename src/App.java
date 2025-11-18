import java.time.LocalTime;
public class App {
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
            System.out.println("""
                    *****************************************
                    *                                       *
                    *       NÚMEROS DIGITALES v1.0          *
                    *                                       *
                    *****************************************
                    *                                       *
                    *   [1] Mostrar secuencia (0 a N)       *
                    *   [2] Número específico               *
                    *   [0] Salir                           *
                    *                                       *
                    *****************************************
                    """);
            int opcion = Integer.parseInt(System.console().readLine());
            limpiarPantalla();
            if (opcion == 1) {
                System.out.print("Introduce un número del 0 al 9: ");

                int num = Integer.parseInt(System.console().readLine());
                limpiarPantalla();
                for (int linea = 0; linea < 7; linea++) { // 7 líneas de altura
                    for (int digito = 0; digito <= num; digito++) { // Cada dígito a mostrar
                        // 1. Configurar booleanos según el dígito actual
                        boolean superior = false;
                        boolean superiorDerecha = false;
                        boolean superiorIzquierda = false;
                        boolean central = false;
                        boolean inferiorIzquierda = false;
                        boolean inferiorDerecha = false;
                        boolean inferior = false;
                        switch (digito) {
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
            } else if (opcion == 2) {
                System.out.print("Introduce un número del 0 al 9: ");
                int num = Integer.parseInt(System.console().readLine());
                limpiarPantalla();
                boolean superior = true;
                boolean superiorDerecha = true;
                boolean superiorIzquierda = true;
                boolean inferiorIzquierda = true;
                boolean inferiorDerecha = true;
                boolean inferior = true;
                boolean central = true;
                switch (num) {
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
                for (int i = 0; i < 7; i++) {
                    switch (i) {
                        case 0:
                            if (superior)
                                DibujarHorizontal(4);
                            break;
                        case 1:
                            if (superiorIzquierda && !superiorDerecha) {
                                System.out.print("*");
                            } else if (superiorIzquierda && superiorDerecha) {
                                System.out.print("*");
                                DibujarVerticalDerecha(4);
                            } else if (superiorDerecha) {
                                DibujarVerticalDerecha(5);
                            }
                            break;

                        case 2:
                            if (superiorIzquierda && !superiorDerecha)
                                System.out.print("*");
                            else if (superiorIzquierda && superiorDerecha) {
                                System.out.print("*");
                                DibujarVerticalDerecha(4);
                            } else if (superiorDerecha) {
                                DibujarVerticalDerecha(5);
                            }
                            break;

                        case 3:
                            if (central) {
                                DibujarHorizontal(4);
                            }
                            break;
                        case 4:
                            if (inferiorIzquierda && !inferiorDerecha)
                                System.out.print("*");
                            else if (inferiorIzquierda && inferiorDerecha) {
                                System.out.print("*");
                                DibujarVerticalDerecha(4);
                            } else if (inferiorDerecha) {
                                DibujarVerticalDerecha(5);
                            }
                            break;

                        case 5:
                            if (inferiorIzquierda && !inferiorDerecha)
                                System.out.print("*");
                            else if (inferiorIzquierda && inferiorDerecha) {
                                System.out.print("*");
                                DibujarVerticalDerecha(4);
                            } else if (inferiorDerecha) {
                                DibujarVerticalDerecha(5);
                            }
                            break;

                        case 6:
                            if (inferior) {
                                DibujarHorizontal(4);
                            }
                            break;
                    }
                    System.out.println();

                }
            } else if (opcion == 0) {
                limpiarPantalla();
            } else {
                limpiarPantalla();
                System.out.println("Opcion no válida");
            }

        } catch (NumberFormatException e) {
            limpiarPantalla();
            System.out.println("Error, entrada no válida");
        } catch (Exception e) {
            limpiarPantalla();
            System.out.println("Error inesperado");
        }
    }
}
