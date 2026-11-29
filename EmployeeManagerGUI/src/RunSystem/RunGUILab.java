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

public class RunGUILab {

    public static void runGUISystem() {
        AdminFileHandler.loadFile();
        DepartmentFileHandling.readFile();
        EmployeeFileHandler.loadFile();   // 1st: fill the list from EmployeeDetails.csv
        LoginScreen logScreen = new LoginScreen();
        logScreen.setVisible(true);
    }

}
