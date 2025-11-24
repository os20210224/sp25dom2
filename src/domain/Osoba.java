package domain;

/**
 *
 * @author Ognjen Sretenovic
 */
public class Osoba {
    private String ime;
    private String prezime;
    private String pol;
    private String mestoPrebivalista;

    public Osoba() {
    }

    public Osoba(String ime, String prezime, String pol, String mestoPrebivalista) {
        this.ime = ime;
        this.prezime = prezime;
        this.pol = pol;
        this.mestoPrebivalista = mestoPrebivalista;
    }

    @Override
    public String toString() {
        return "Osoba{" + "ime=" + ime + ", prezime=" + prezime + ", pol=" + pol + ", mestoPrebivalista=" + mestoPrebivalista + '}';
    }

    public String getMestoPrebivalista() {
        return mestoPrebivalista;
    }

    public void setMestoPrebivalista(String mestoPrebivalista) {
        this.mestoPrebivalista = mestoPrebivalista;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getPol() {
        return pol;
    }

    public void setPol(String pol) {
        this.pol = pol;
    }
    
    
    
}
