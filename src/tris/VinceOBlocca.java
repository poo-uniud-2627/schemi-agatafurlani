// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import java.util.ArrayList;
import java.util.List;

import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        List<Mossa> valide = elencaValide(partita);
        Segno io = partita.getTurno();
        Segno altro = io.altro();

        for (Mossa m : valide) {
            if (vinceLaPartita(partita, io, m)) {
                return m;
            }
        }

        for (Mossa m : valide) {
            if (vinceTrisPiccolo(partita, io, m.rigaGrande(), m.colonnaGrande(), m.riga(), m.colonna())) {
                return m;
            }
        }
        for (Mossa m : valide) {
            if (vinceTrisPiccolo(partita, altro, m.rigaGrande(), m.colonnaGrande(), m.riga(), m.colonna())) {
                return m;
            }
        }

        if (!valide.isEmpty()) {
            return valide.get(0);
        } else {
            throw new IllegalStateException("Nessuna mossa valida: la partita è finita.");
        }
    }

    private List<Mossa> elencaValide(UltimateTris partita) {
        List<Mossa> valide = new ArrayList<>();
        for (int rigaGrande = 0; rigaGrande < 3; rigaGrande++) {
            for (int colonnaGrande = 0; colonnaGrande < 3; colonnaGrande++) {
                for (int riga = 0; riga < 3; riga++) {
                    for (int colonna = 0; colonna < 3; colonna++) {
                        if (partita.isValida(rigaGrande, colonnaGrande, riga, colonna)) {
                            valide.add(new Mossa(rigaGrande, colonnaGrande, riga, colonna));
                        }
                    }
                }
            }
        }
        return valide;
    }

    private boolean vinceTrisPiccolo(UltimateTris partita, Segno segno, int rigaGrande, int colonnaGrande, int riga, int colonna) {
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno s = partita.get(rigaGrande, colonnaGrande, r, c);
                if (s != null) {
                    copia.metti(r, c, s);
                }
            }
        }
        copia.metti(riga, colonna, segno);
        return (copia.tris() != null);
    }

    private boolean vinceLaPartita(UltimateTris partita, Segno segno, Mossa m) {
        Griglia<Segno> copiaGrande = new Griglia<>(3, 3);
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                Segno s = partita.getVincitore(rg,cg);
                if (s != null) {
                    copiaGrande.metti(rg, cg, s);
                }
            }
        }
        if (vinceTrisPiccolo(partita, segno, m.rigaGrande(), m.colonnaGrande(), m.riga(), m.colonna())) {
            copiaGrande.metti(m.rigaGrande(), m.colonnaGrande(), segno);
        }
        return (copiaGrande.tris() != null);
    }
}
