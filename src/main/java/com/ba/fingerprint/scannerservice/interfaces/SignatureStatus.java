package com.ba.fingerprint.scannerservice.interfaces;
import com.ba.fingerprint.scannerservice.exception.SingnatureException;

import java.io.File;

public interface SignatureStatus {
    void onStart(String message);

    void onPreview(File image);

    void onCompleted(File image);

    void onError(SingnatureException singnatureException);
}
