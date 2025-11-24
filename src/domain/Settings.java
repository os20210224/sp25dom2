package domain;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 *
 * @author Ognjen Sretenovic
 */
public class Settings implements Serializable {
    private String ime;
    private String prezime;
    private String pol;
    private String mestoPrebivalista;

    public Settings() {
    }

    public Settings(String ime, String prezime, String pol, String mestoRodjenja) {
        this.ime = ime;
        this.prezime = prezime;
        this.pol = pol;
        this.mestoPrebivalista = mestoRodjenja;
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
    
    public static void saveSettings(Settings settings) {
        ObjectOutputStream out = null;
        try {
            out = new ObjectOutputStream(new FileOutputStream("settings"));
            out.writeObject(settings);
            out.close();
        } catch (FileNotFoundException ex) {
            System.getLogger(Settings.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(Settings.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            if (out != null) {
                try {
                    out.close();
                } catch (IOException ex) {
                    System.getLogger(Settings.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
        }
    }
    
    public static Settings loadSettings() {
        ObjectInputStream in = null;
        try {
            in = new ObjectInputStream(new FileInputStream("settings"));
            Object obj = in.readObject();
            if (obj instanceof Settings) {
                return (Settings) obj;
            }
        } catch (Exception e) {
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException ex) {
                    System.getLogger(Settings.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
        }
        return null;
    }  
    
}
