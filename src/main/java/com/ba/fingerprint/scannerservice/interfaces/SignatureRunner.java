package com.ba.fingerprint.scannerservice.interfaces;

import com.dermalog.biometricpassportsdk.BiometricPassportException;

public interface SignatureRunner {
    void setSignatureStatus(SignatureStatus signatureStatus);
    void start();
    void stopCapture() throws BiometricPassportException;
}
