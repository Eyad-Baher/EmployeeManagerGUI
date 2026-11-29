/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LoginBackend;

import static LoginBackend.AdminManager.admins;
import static LoginBackend.AdminManager.loadAdmins;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author Lina Islam
 */
public class AdminFileHandler {
    
    public static final String AFILENAME ="AdminDetails.csv";
    
    public static void loadFile()
    {
        BufferedReader freader = null;
        try {
            String line;
            admins.clear();
            freader = new BufferedReader(new FileReader(AFILENAME));
            while((line=freader.readLine()) != null)
            {
                parseDetails(line);
            }
            freader.close();
        } catch (FileNotFoundException ex) {
            return;
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Error occured while loading", "Error", JOptionPane.ERROR_MESSAGE);
            }
        
    }
    
    public static void parseDetails(String details){
        String[] splitDetails = details.trim().split(",");
        String adminName= splitDetails[0];
        String adminPassword = splitDetails[1];
        loadAdmins(adminName,adminPassword);
        
    }
    
}
