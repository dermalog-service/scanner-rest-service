package com.ba.fingerprint.scannerservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class FingerScannerResponse {
    private String fingerImageName;
    private String fingerPrintData;

}
