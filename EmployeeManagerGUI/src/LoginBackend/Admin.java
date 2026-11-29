/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LoginBackend;

/**
 *
 * @author Lina Islam
 */
public class Admin {
    String adminName;
    String password;
    
    private static String adminNameCorrect;
    private static String adminPasswordCorrect;

    public static String getAdminNameCorrect() {
        return adminNameCorrect;
    }

    public static void setAdminNameCorrect(String adminNameCorrect) {
        Admin.adminNameCorrect = adminNameCorrect;
    }

    public static String getAdminPasswordCorrect() {
        return adminPasswordCorrect;
    }

    public static void setAdminPasswordCorrect(String adminPasswordCorrect) {
        Admin.adminPasswordCorrect = adminPasswordCorrect;
    }

    public Admin(String adminName, String password) {
        this.adminName = adminName;
        this.password = password;
    }

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public String getPassword() {
        return password;
    }

    
    
    
}
