package main;

import domain.Osoba;
import domain.Settings;
import form.frmConfig;
import form.frmMain;
import form.frmUnesiOsobu;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JFrame;
import javax.swing.JPanel;
import panel.InputPanel;
import panel.cmbInputPanel;
import panel.txtInputPanel;

/**
 *
 * @author Ognjen Sretenovic
 */
public class Main {
    
    static JFrame frmMain;
    static JFrame frmConfig;
    static JFrame frmUnesiOsobu;
    static Settings settings;
    
    public static void main(String[] args) {
        Main main = new Main();
        frmMain = new frmMain(main);
        frmMain.setTitle("Osoba");
        frmMain.setLocationRelativeTo(null);
        frmMain.setVisible(true);
        frmMain.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent ke) {
            }
            @Override
            public void keyPressed(KeyEvent ke) {
                closeWindow(frmMain, ke);
            }
            @Override
            public void keyReleased(KeyEvent ke) {
            }
        });
        
    }
    
    public void config() {
        System.out.println("config");
        frmConfig = new frmConfig(this);
        frmConfig.setLocationRelativeTo(frmMain);
        frmConfig.setVisible(true);
        frmConfig.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    
    public void unesiOsobu() {
        System.out.println("unesi osobu");
        frmUnesiOsobu = new frmUnesiOsobu(this);
        frmUnesiOsobu.setLocationRelativeTo(frmMain);
        frmUnesiOsobu.setTitle("Unesi Osobu");
        frmUnesiOsobu.setVisible(true);
        frmUnesiOsobu.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    
    public void saveSettings(Settings settings) {
        Settings.saveSettings(settings);
    }
    
    public void saveOsoba(Osoba osoba) {
        System.out.println(osoba.toString());
    }
    
    public static void closeWindow(JFrame window, KeyEvent ke) {
        if (ke.getKeyCode() == 27 || ke.getKeyCode() == 81) {
            window.dispose();
        }
    }
    
}
