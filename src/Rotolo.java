import java.io.Serializable;

public class Rotolo implements Serializable {
    private static final long serialVersionUID = 1L;

    private String codice;
    private String tipoTessuto;
    private String coloreFantasia;
    private double lunghezzaTotale;
    private double larghezza;
    private String fornitore;
    private double disponibile;

    public Rotolo(String codice, String tipoTessuto, String coloreFantasia, double lunghezzaTotale, double larghezza, String fornitore) {
        this.codice = codice;
        this.tipoTessuto = tipoTessuto;
        this.coloreFantasia = coloreFantasia;
        this.lunghezzaTotale = lunghezzaTotale;
        this.larghezza = larghezza;
        this.fornitore = fornitore;
        this.disponibile = lunghezzaTotale;
    }

    public String getCodice() { 
        return codice; 
    }
    
    public String getTipoTessuto() { 
        return tipoTessuto; 
    }
    public String getColoreFantasia() { 
        return coloreFantasia; 
    }
    
    public double getLunghezzaTotale() { 
        return lunghezzaTotale; 
    }
    
    public double getLarghezza() { 
        return larghezza; 
    }
    
    public String getFornitore() { 
        return fornitore; 
    }
    
    public double getDisponibile() { 
        return disponibile; 
    }

    public void preleva(double metri) {
        if (metri > 0 && metri <= disponibile) {
            disponibile -= metri;
        } else {
            throw new IllegalArgumentException("Quantità non valida o insufficiente");
        }
    }

    @Override
    public String toString() {
        return codice + " | " + tipoTessuto + " " + coloreFantasia + " | Disponibile: " + disponibile + "m / " + lunghezzaTotale + "m";
    }
}
