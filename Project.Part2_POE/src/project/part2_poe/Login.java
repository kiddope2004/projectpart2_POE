/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.part2_poe;

/**
 *
 * @author THABISO TJALE
 */
public class Login {
     

    private String storedUsername;
    private String storedPassword;
    private String storedCell;

    // Username Validation
    public boolean checkUserName(String username) {

        return username.contains("_") && username.length() <= 5;
    }

    // Password Validation
    public boolean checkPasswordComplexity(String password) {

        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {

            if (Character.isUpperCase(c)) {
                hasCapital = true;
            }

            if (Character.isDigit(c)) {
                hasNumber = true;
            }

            if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }

        return password.length() >= 8
                && hasCapital
                && hasNumber
                && hasSpecial;
    }

    // Cell Validation
    public boolean checkCellPhoneNumber(String cell) {

        return cell.startsWith("+27") && cell.length() == 12;
    }

    // Register User
    public String registerUser(String username,
                               String password,
                               String cell) {

        if (!checkUserName(username)) {
            return "Username is not correctly formatted.";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted.";
        }

        if (!checkCellPhoneNumber(cell)) {
            return "Cell phone number is incorrectly formatted.";
        }

        storedUsername = username;
        storedPassword = password;
        storedCell = cell;

        return "User registered successfully.";
    }

    // Login Verification
    public boolean loginUser(String username, String password) {

        return username.equals(storedUsername)
                && password.equals(storedPassword);
    }

    // Login Status
    public String returnLoginStatus(String username, String password) {

        if (loginUser(username, password)) {
            return "Welcome " + username + ", it is great to see you.";
        } else {
            return "Username or password incorrect.";
        }
    }
}

