package com.ba.fingerprint.scannerservice.interfaces;

import com.ba.fingerprint.scannerservice.exception.FingerprintException;

import java.io.File;
import java.util.List;

public interface FingerprintStatus {
    void onStart(String message);

    void onPreview(File image);

    void onCompleted(List<File> images);

    void onError(FingerprintException connectException);
}
