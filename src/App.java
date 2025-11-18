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
        System.out.println("Pintando el número 5:");
        int num = 5;
        boolean superior = true; // Barra superior
        boolean superiorDerecha = true; // Barra superior derecha
        boolean superiorIzquierda = true; // Barra superior derecha
        boolean central = true; // Barra central
        boolean inferiorIzquierda = true; // Barra inferior izquierda
        boolean inferiorDerecha = true; // Barra inferior derecha
        boolean inferior = true; // Barra inferior

        switch (num) {
            case 5:
                superiorDerecha = false;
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
                    if (superiorIzquierda) {
                        System.out.print("*");
                    } else if (superiorDerecha) {
                        DibujarVerticalDerecha(5);
                    }
                    break;

                case 2:
                    if (superiorIzquierda)
                        System.out.print("*");
                    else if (superiorDerecha) {
                        DibujarVerticalDerecha(5);
                    }
                    break;

                case 3:
                    if (central) {
                        DibujarHorizontal(4);
                    }
                    break;
                case 4:
                    if (inferiorIzquierda)
                        System.out.print("*");
                    else if (inferiorDerecha) {
                        DibujarVerticalDerecha(5);
                    }
                    break;

                case 5:
                    if (inferiorIzquierda)
                        System.out.print("*");
                    else if (inferiorDerecha) {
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
