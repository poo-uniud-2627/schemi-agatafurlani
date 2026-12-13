// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import java.util.ArrayList;
import java.util.List;

/**
 * Lo spettatore che scrive la cronaca di una partita: una riga per ogni mossa, e una riga in più
 * quando la mossa vince un tris piccolo o fa finire la partita. Le righe, nell'ordine:
 *   «X 1 1 0 2»                    la mossa: il segno, poi rigaGrande, colonnaGrande, riga, colonna;
 *   «X vince il tris piccolo 1 1»  se con quella mossa X ha vinto il tris piccolo (1, 1);
 *   «X vince la partita»           se con quella mossa X ha vinto la partita;
 *   «Pari»                         se con quella mossa la partita è finita e nessuno l'ha vinta.
 * Gli spazi sono uno solo, nessuno spazio in fondo.
 */
public class Cronaca implements Spettatore {
    private List<String> righe = new ArrayList<>();
    private UltimateTris partita;

    /** Una cronaca ancora vuota della partita. Per scriverla va aggiunta come spettatore della stessa partita. */
    public Cronaca(UltimateTris partita) {
        this.partita = partita;
    }

    @Override
    public void mossaFatta(Mossa mossa, Segno segno) {
        String cronacaMossa = segno + " " + mossa.rigaGrande() + " " + mossa.colonnaGrande()+ " " + mossa.riga() + " " + mossa.colonna();
        Segno vittoriaPiccola = null;
        String cronacaVittoriaGrande = null;
        String cronacaVittoriaPiccola = segno + " vince il tris piccolo " + mossa.rigaGrande() + " " + mossa.colonnaGrande();

        if (partita.getVincitore(mossa.rigaGrande(), mossa.colonnaGrande()) != null) {
            vittoriaPiccola = partita.getVincitore(mossa.rigaGrande(), mossa.colonnaGrande());
        }
        if (partita.isFinita()) {
            if (partita.getVincitore() == null) {
                cronacaVittoriaGrande = "Pari";
            } else {
                cronacaVittoriaGrande = segno + " vince la partita";
            }
        }

        righe.add(cronacaMossa);
        if (vittoriaPiccola != null) {
            righe.add(cronacaVittoriaPiccola);
        }
        if (partita.isFinita()) {
            righe.add(cronacaVittoriaGrande);
        }
    }

    /** Le righe scritte fin qui, in una lista nuova: cambiarla non cambia la cronaca. */
    public List<String> getRighe() {
        List<String> righeCopia = new ArrayList<>(righe);
        return righeCopia;
    }
}
