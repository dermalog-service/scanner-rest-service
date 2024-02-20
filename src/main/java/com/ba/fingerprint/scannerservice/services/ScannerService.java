package com.ba.fingerprint.scannerservice.services;

import com.ba.fingerprint.scannerservice.dtos.DeviceStatus;
import com.ba.fingerprint.scannerservice.exception.FingerprintException;
import com.ba.fingerprint.scannerservice.exception.SingnatureException;
import com.ba.fingerprint.scannerservice.interfaces.DermalogRunner;
import com.ba.fingerprint.scannerservice.interfaces.FingerprintStatus;
import com.ba.fingerprint.scannerservice.interfaces.SignatureRunner;
import com.ba.fingerprint.scannerservice.interfaces.SignatureStatus;
import com.ba.fingerprint.scannerservice.scan.FingerNFIQScanner;
import com.ba.fingerprint.scannerservice.scan.FingerPrintConnector;
import com.ba.fingerprint.scannerservice.scan.SignatureTask;
import com.ba.fingerprint.scannerservice.utils.FileCompress;
import com.ba.fingerprint.scannerservice.utils.FileUtils;
import com.dermalog.biometricpassportsdk.BiometricPassportException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ScannerService {

    public DeviceStatus getDeviceStatus()throws Throwable {
        return checkFingerprintStatus();
    }

    private DeviceStatus checkFingerprintStatus() throws BiometricPassportException {
        FingerPrintConnector.openDeviceV2(FingerPrintConnector.getBiometricPassportSdk());
        return new DeviceStatus(true);
    }

    public Object scanRightHand() throws Throwable {
        Timer timer = null;
        try {
            final Map<String, String>[] data = new Map[]{null};
            final String[] ERROR_MESSAGE = {null};
            DermalogRunner runner = new FingerNFIQScanner();
            timer = new Timer();
            requestTimeOut(timer, runner, 15, ERROR_MESSAGE);
            rightHand(runner, data, ERROR_MESSAGE);
            log.info("device: start");
            runner.start();
            if (Objects.nonNull(ERROR_MESSAGE[0])) {
                throw new FingerprintException(ERROR_MESSAGE[0]);
            }
            return data[0];
        } catch (Exception e) {
            throw new FingerprintException(e.getMessage());
        } finally {
            closeTimer(timer);
        }

    }


    public Object scanLeftHand() throws Throwable {
        Timer timer = null;
        try {
            final Map<String, String>[] data = new Map[]{null};
            final String[] ERROR_MESSAGE = {null};
            DermalogRunner runner = new FingerNFIQScanner();
            timer = new Timer();
            requestTimeOut(timer, runner, 15, ERROR_MESSAGE);
            leftHand(runner, data, ERROR_MESSAGE);
            log.info("device: start");
            runner.start();
            if (Objects.nonNull(ERROR_MESSAGE[0])) {
                throw new FingerprintException(ERROR_MESSAGE[0]);
            }
            return data[0];
        } catch (Exception e) {
            throw new FingerprintException(e.getMessage());
        } finally {
            closeTimer(timer);
        }

    }

    private void closeTimer(Timer timer) {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
    }

    public Object scanLeftRightThumb() throws Throwable {
        Timer timer = null;
        try {
            final Map<String, String>[] data = new Map[]{null};
            final String[] ERROR_MESSAGE = {null};
            DermalogRunner runner = new FingerNFIQScanner();
            timer = new Timer();
            requestTimeOut(timer, runner, 15, ERROR_MESSAGE);
            leftRightThumb(runner, data, ERROR_MESSAGE);
            log.info("device: start");
            runner.start();
            if (Objects.nonNull(ERROR_MESSAGE[0])) {
                throw new FingerprintException(ERROR_MESSAGE[0]);
            }
            return data[0];
        } catch (Exception e) {
            throw new FingerprintException(e.getMessage());
        } finally {
            closeTimer(timer);
        }

    }

    public Object captureSignature() throws Throwable {
        Timer timer = null;
        try {
            final Map<String, String>[] data = new Map[]{null};
            final String[] ERROR_MESSAGE = {null};
            SignatureRunner runner = new SignatureTask();
            timer = new Timer();
            requestTimeOut(timer, runner, 15, ERROR_MESSAGE);
            scanSignature(runner, data, ERROR_MESSAGE);
            log.info("device: start");
            runner.start();
            log.info("device: stop");
            if (Objects.nonNull(ERROR_MESSAGE[0])) {
                throw new FingerprintException(ERROR_MESSAGE[0]);
            }
            return data[0];
        } catch (Exception e) {
            throw new FingerprintException(e.getMessage());
        } finally {
            closeTimer(timer);
        }

    }

    private void rightHand(DermalogRunner runner, Map<String, String>[] data, String[] ERROR_MESSAGE) {
        runner.setOnRightHandFingerStatus(new FingerprintStatus() {
            @Override
            public void onStart(String message) {

            }

            @Override
            public void onPreview(File image) {

            }

            @Override
            public void onCompleted(List<File> images) {
                log.info("Fingerprint successfully captured...");
                data[0] = manageData(images);
                runner.stopCapture();
            }

            @Override
            public void onError(FingerprintException connectException) {
                runner.stopCapture();
                ERROR_MESSAGE[0] = connectException.getMessage();
            }
        });
    }


    private void leftHand(DermalogRunner runner, Map<String, String>[] data, String[] ERROR_MESSAGE) {
        runner.setOnLeftHandFingerStatus(new FingerprintStatus() {
            @Override
            public void onStart(String message) {

            }

            @Override
            public void onPreview(File image) {

            }

            @Override
            public void onCompleted(List<File> images) {
                log.info("Fingerprint successfully captured...");
                data[0] = manageData(images);
                runner.stopCapture();
            }

            @Override
            public void onError(FingerprintException connectException) {
                runner.stopCapture();
                ERROR_MESSAGE[0] = connectException.getMessage();
            }
        });
    }


    private void leftRightThumb(DermalogRunner runner, Map<String, String>[] data, String[] ERROR_MESSAGE) {
        runner.setOnLeftRightThumbFingerStatus(new FingerprintStatus() {
            @Override
            public void onStart(String message) {

            }

            @Override
            public void onPreview(File image) {

            }

            @Override
            public void onCompleted(List<File> images) {
                log.info("Fingerprint successfully captured...");
                data[0] = manageData(images);
                runner.stopCapture();
            }

            @Override
            public void onError(FingerprintException connectException) {
                runner.stopCapture();
                ERROR_MESSAGE[0] = connectException.getMessage();
            }
        });
    }


    private void scanSignature(SignatureRunner runner, Map<String, String>[] data, String[] ERROR_MESSAGE) {
        runner.setSignatureStatus(new SignatureStatus() {
            @Override
            public void onStart(String message) {

            }

            @Override
            public void onPreview(File image) {

            }

            @Override
            public void onCompleted(File image) {
                log.info("Signature successfully captured...");
                data[0] = manageData(Collections.singletonList(image));
            }

            @Override
            public void onError(SingnatureException singnatureException) {
                ERROR_MESSAGE[0] = singnatureException.getMessage();
            }

        });
    }



    private void requestTimeOut(Timer timer, DermalogRunner runner, long inSec, String[] ERROR_MESSAGE) {
        timer.schedule(new TimerTask() {
            int n = 0;

            @Override
            public void run() {
                System.out.println(n);
                if (++n == inSec) {
                    runner.stopCapture();
                    timer.cancel();
                    ERROR_MESSAGE[0] = "Please try again within " + inSec + " sec.";
                }
            }
        }, 1000, 1000);

    }

    private void requestTimeOut(Timer timer, SignatureRunner runner, long inSec, String[] ERROR_MESSAGE) {
        timer.schedule(new TimerTask() {
            int n = 0;

            @Override
            public void run() {
                System.out.println(n);
                if (++n == inSec) {
                    try {
                        runner.stopCapture();
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                    timer.cancel();
                    ERROR_MESSAGE[0] = "Please try again within " + inSec + " sec.";
                }
            }
        }, 1000, 1000);

    }

    public Map<String, String> manageData(List<File> list) {
        return list.stream().collect(Collectors.toMap(d -> d.getName().split("\\.")[0], d -> FileUtils.fileToBase64String(FileCompress.imageCompress(d))));
    }
}
