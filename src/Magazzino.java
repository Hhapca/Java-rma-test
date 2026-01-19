import java.io.*;
import java.util.*;

public class Magazzino implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Rotolo> rotoli = new ArrayList<>();
    private List<Prelievo> prelievi = new ArrayList<>();

    public void aggiungiRotolo(Rotolo r) {
        rotoli.add(r);
    }

    public List<Rotolo> getRotoli() {
        return rotoli;
    }

    public List<Prelievo> getPrelievi() {
        return prelievi;
    }

    public Rotolo trovaRotolo(String codice) {
        for (Rotolo r : rotoli) {
            if (r.getCodice().equalsIgnoreCase(codice)) return r;
        }
        return null;
    }

    public void prelevaTessuto(String codiceRotolo, double metri, String progetto) {
        Rotolo r = trovaRotolo(codiceRotolo);
        if (r != null) {
            r.preleva(metri);
            prelievi.add(new Prelievo(codiceRotolo, metri, progetto));
        } else {
            throw new IllegalArgumentException("Rotolo non trovato: " + codiceRotolo);
        }
    }

    public boolean salvaSuFile(String path){
        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File(path)));
            oos.writeObject(this);
            oos.flush();
            oos.close();
            return true;
        }catch(Exception e){
            return false;
        }
    }

    public static Magazzino caricaDaFile(String path){
        try{
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File(path)));
            Magazzino m = (Magazzino)ois.readObject();
            ois.close();
            return m;
        }catch(Exception e){
            return new Magazzino();
        }
    }
}
