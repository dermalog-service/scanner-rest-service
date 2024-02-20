package com.ba.fingerprint.scannerservice.utility;

import org.springframework.core.io.ClassPathResource;

import java.io.File;
import java.io.IOException;

public class FileUtils {
    private FileUtils() {
    }

    public static File getFile(String fileName){
        ClassPathResource classPathResource = new ClassPathResource((fileName == null || fileName.isEmpty())?"image.jpg":fileName);
        try {
           return classPathResource.getFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
