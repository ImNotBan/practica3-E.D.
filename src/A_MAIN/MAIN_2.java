package A_MAIN;

// Datos:
// Los clientes llegan cada 15 N, donde N es una unidad de tiempo
// desde que llega a la ventanilla hasta que compra la entrada y se marcha, 120 N
// el numero máximo de ventanillas es 10
// La simulación se hará con 100 clientes
// Implementar una cola genérica con lista simplemente enlazada

import C_CUES.Simulation;

public class MAIN_2 {
    public static void main(String[] args) {

        int millor = -1;

        System.out.println("\nResultats de la simulació:\n");

        for (int m = 1; m <= 10; m++) {
            double mitja = Simulation.simulate(m, 100);
            System.out.printf("Nombre de caixers: %d Temps mitjà en ser atesos (en segons): %.0f%n",
                    m, mitja);

            // Buscar el primer numero de caixers que compleixi <= 120s
            if (millor == -1 && mitja <= 120.0) millor = m;
        }

        System.out.println();

        if (millor != -1) {
            System.out.println("CALEN " + millor + " CAIXERS.");
        } else {
            System.out.println("Ni amb 10 caixers s'arriba a ≤ 2 minuts d'espera mitjana.");
        }
    }
}
