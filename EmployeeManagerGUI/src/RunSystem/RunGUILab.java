/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RunSystem;

/**
 *
 * @author HP
 */
import DepartmentBackend.DepartmentFileHandling;
import EmployeeBackend.EmployeeFileHandler;
import LoginBackend.AdminFileHandler;
import LoginFrontend.*;
import javax.swing.SwingUtilities;

public class RunGUILab {

    public static void runGUISystem() {
        AdminFileHandler.loadFile();
        DepartmentFileHandling.readFile();
        EmployeeFileHandler.loadFile();
        SwingUtilities.invokeLater(() -> {
            LoginScreen login = new LoginScreen();
            login.setVisible(true);
        });
    }

}
