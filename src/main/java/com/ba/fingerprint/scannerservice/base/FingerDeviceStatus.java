package com.ba.fingerprint.scannerservice.base;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class FingerDeviceStatus {
    private Boolean isBusy;
    private String cause;
}
