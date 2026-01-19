import java.io.Serializable;
import java.time.LocalDate;

public class Prelievo implements Serializable {
    private static final long serialVersionUID = 1L;

    private String codiceRotolo;
    private LocalDate data;
    private double metriPrelevati;
    private String progettoDestinazione;

    public Prelievo(String codiceRotolo, double metriPrelevati, String progettoDestinazione) {
        this.codiceRotolo = codiceRotolo;
        this.metriPrelevati = metriPrelevati;
        this.progettoDestinazione = progettoDestinazione;
        this.data = LocalDate.now();
    }

    public String getCodiceRotolo() { 
        return codiceRotolo; 
    }
    
    public LocalDate getData() { 
        return data; 
    }
    
    public double getMetriPrelevati() { 
        return metriPrelevati; 
    }
    
    public String getProgettoDestinazione() { 
        return progettoDestinazione; 
    }

    @Override
    public String toString() {
        return data + " | Rotolo " + codiceRotolo + " | Prelievo: " + metriPrelevati + "m" + " | Progetto: " + progettoDestinazione;
    }
}