package com.securelogin;

public interface Authenticator {
    void sendOTP(String email);
    boolean verifyMFA(String enteredOTP);
}
