package com.ba.fingerprint.scannerservice.utility;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileResource {

    private FileResource() {
    }


    public static String getAppPath() {
        String appPath = "";
        try {
            File directory = new File(". ");
            appPath = directory.getCanonicalPath();
            if (appPath != null && appPath.length() > 0 && appPath.charAt(appPath.length() - 1) == ' ') {
                appPath = appPath.substring(0, appPath.length() - 2);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return appPath;
    }

    public static Path initAndGetUploadFolderPath(){
        Path uploadsFolderPath = Paths.get("fingerImage");
        try {
            if (Files.isExecutable(uploadsFolderPath)) {
                return uploadsFolderPath;
            }
            Files.createDirectories(uploadsFolderPath);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize folder for upload!");
        }
        return uploadsFolderPath;
    }

    public static MultipartFile getMultipartFile(Path path){
        String name = "file.pdf";
        String originalFileName = "file.pdf";
        //  String contentType = "text/plain";
        String contentType = "text/pdf";
        byte[] content;
        try {
            content = Files.readAllBytes(path);
        } catch (IOException e) {
            throw new RuntimeException("Can't create multipartFile!");
        }
        return new MockMultipartFile(name,
                originalFileName, contentType, content);

    }

    public static Path getResolvePath(Path folderPath, String originalFilename) {
        return folderPath.resolve(originalFilename);
    }

}
