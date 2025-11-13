package com.securelogin;

import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;

public class SecureLoginApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            UserManager userManager = new UserManager();
            EmailAuth emailAuth = new EmailAuth();

            LoginGUI gui = new LoginGUI();

            gui.setLoginAction(e -> {
                String email = gui.getEmail();
                String password = gui.getPassword();

                User user = userManager.loginUser(email, password);

                if (user != null) {
                    emailAuth.sendOTP(user.getEmail());
                    String otp = JOptionPane.showInputDialog(null, "Enter the OTP sent to your email:");

                    if (emailAuth.verifyMFA(otp)) {
                        JOptionPane.showMessageDialog(null, "🎉 Login Successful!");
                    } else {
                        JOptionPane.showMessageDialog(null, "❌ Invalid OTP. Login failed.");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "❌ Invalid email or password.");
                }
            });

        });
    }
}
