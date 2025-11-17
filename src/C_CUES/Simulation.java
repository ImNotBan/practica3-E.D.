package C_CUES;

import java.util.*;

public class Simulation {
    public static double simulate(int nCaixers, int nClient) {
        final int iArrivada = 15;
        final int tServei = 120;
        int[] tCaixers = new int[nCaixers];
        double tTotal = 0;

        ListCua<Cliente> cua = new ListCua<>();

        // generar un client cada 15 unitats de temps
        for (int i = 0; i < nClient; i++) {
            int tArrivada = i * iArrivada;
            cua.inserir(new Cliente(tArrivada));
        }

        //processem la cua
        while(!cua.isEmpty()) {
            Cliente client = cua.treure();
            int CaixerLliure = 0;

            // Recorrem els caixers per saber quin acaba avans
            for (int i = 1; i < nCaixers; i++) {
                if (tCaixers[i] < tCaixers[CaixerLliure]) {
                    // Si el trobem, el temps mes rapid cambia al caixer actual
                    CaixerLliure = i;
                }
            }

            // si el client arriva i el caixer esta lliure, no cal esperar
            // si el temps del client es mes gran, s'ha de esperar, i si es mes petit, s'ha de esperar
            int tInici = Math.max(client.getArrivada(), tCaixers[CaixerLliure]);

            int tFi = tInici + tServei;

            // assignar el temps de sortida al client
            client.setSortida(tFi);
            // Ocupem el caixer (assignar el temps)
            tCaixers[CaixerLliure] = tFi;
            //Sumar el temps que ha tardat el client
            tTotal += client.Total();
        }
        return tTotal / nClient;
    }
}
