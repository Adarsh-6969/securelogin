package com.securelogin;

import java.util.Random;

public class EmailAuth {

    private String generatedOTP;

    public void sendOTP(String email) {
        generatedOTP = String.format("%06d", new Random().nextInt(999999));
        System.out.println("OTP sent to " + email + ": " + generatedOTP); // console (still helpful)

        // ✅ Optional: Show OTP directly in UI (for testing / college project)
        javax.swing.JOptionPane.showMessageDialog(null,
                "Your OTP is: " + generatedOTP,
                "OTP Sent",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    public boolean verifyMFA(String otpEntered) {
        return generatedOTP != null && generatedOTP.equals(otpEntered);
    }
}
