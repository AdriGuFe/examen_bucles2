public class App {

    public static void DibujarHorizontal(int num) {
        for (int i = 0; i < num; i++) {
            if (i == 0)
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

    public static void main(String[] args) throws Exception {
        System.out.print("Introduce un número del 0 al 9: ");
        int num = Integer.parseInt(System.console().readLine());
        boolean superior = true; // Barra superior
        boolean superiorDerecha = true; // Barra superior derecha
        boolean superiorIzquierda = true; // Barra superior derecha
        boolean central = true; // Barra central
        boolean inferiorIzquierda = true; // Barra inferior izquierda
        boolean inferiorDerecha = true; // Barra inferior derecha
        boolean inferior = true; // Barra inferior
        System.out.printf("Número %d en formato digital: %n%n",num);
        switch (num) {
            case 0:
                central = false;
                break;
            case 1:
                superior = false;
                superiorIzquierda = false;
                central = false;
                inferiorIzquierda = false;
                inferior = false;
                break;

            case 2:
                superiorIzquierda = false;
                inferiorDerecha = false;
                break;
            case 3:
                inferiorIzquierda = false;
                superiorIzquierda = false;
                break;
            case 4:
                superior = false;
                inferiorIzquierda = false;
                inferior = false;
                break;

            case 5:
                superiorDerecha = false;
                inferiorIzquierda = false;
                break;
            case 6:
                superiorDerecha = false;
                break;
            case 7:
                superiorIzquierda = false;
                central = false;
                inferiorIzquierda = false;
                inferior = false;
                break;
            case 8:
                break;
            case 9:
                inferiorIzquierda = false;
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

    }
}
