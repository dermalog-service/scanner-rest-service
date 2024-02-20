package com.ba.fingerprint.scannerservice.resources;


import com.ba.fingerprint.scannerservice.services.ScannerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RequiredArgsConstructor
@FingerRootApi
public class FingerPrintResource {

    private final ScannerService service;

    @GetMapping("device-status")
    public ResponseEntity<?> deviceStatus() throws Throwable {
        return new ResponseEntity<>(service.getDeviceStatus(), HttpStatus.OK);
    }

    @GetMapping("scan-right-hand")
    public ResponseEntity<?> scanRightHand() throws Throwable {
        return new ResponseEntity<>(service.scanRightHand(), HttpStatus.OK);
    }

    @GetMapping("scan-left-hand")
    public ResponseEntity<?> scanLeftHand() throws Throwable {
        return new ResponseEntity<>(service.scanLeftHand(), HttpStatus.OK);
    }

    @GetMapping("scan-left-right-thumb")
    public ResponseEntity<?> scanLeftRightThumb() throws Throwable {
        return new ResponseEntity<>(service.scanLeftRightThumb(), HttpStatus.OK);
    }

    @GetMapping("signature")
    public ResponseEntity<?> captureSignature() throws Throwable {
        return new ResponseEntity<>(service.captureSignature(), HttpStatus.OK);
    }



}
