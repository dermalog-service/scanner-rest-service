package com.ba.fingerprint.scannerservice.utils;


import com.ba.fingerprint.scannerservice.base.AppConstants;
import com.ba.fingerprint.scannerservice.base.FileConstant;
import com.ba.fingerprint.scannerservice.common.storage.ImageSaver;
import com.ba.fingerprint.scannerservice.model.ConfigBean;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.io.*;
import java.util.Optional;

@Component
public class AppUtils {
    public static final String APP_CONFIG = "app_config.json";
    private final ObjectMapper objectMapper;
    private final ModelMapper modelMapper;

    private AppUtils(ObjectMapper objectMapper, ModelMapper modelMapper) {
        this.objectMapper = objectMapper;
        this.modelMapper = modelMapper;
    }


    public void initConfigFile() throws IOException {
        File configFile = new File(ImageSaver.HOME_PATH + "\\" + FileConstant.CONFIGURE_FOLDER + "\\" + APP_CONFIG);
        if (configFile.exists()) {
            return;
        }
        writeDefaultDataIntoConfigFile(configFile);
    }

    private void writeDefaultDataIntoConfigFile(File configFile) {
        final ConfigBean configBean = ConfigBean.builder()
                .baseUrl(AppConstants.getBaseUrl())
                .baseUrlForImageMatch(AppConstants.getBaseUrlForImageMatch())
                .enableSignatureMatch(Boolean.TRUE)
                .enableImageMatch(Boolean.TRUE)
                .build();
//        final Gson gson = new Gson();
//        final String json = gson.toJson(configBean);

        FileWriter fw = null;
        try {
            fw = new FileWriter(configFile, true);
            fw.write(objectMapper.writeValueAsString(configBean)); //appends the string to the file
            fw.close();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        } finally {
            fw = null;
        }
    }


    public  ConfigBean loadConfigFile() throws JsonProcessingException {

        String json = null;
        try {
            final File file = new File(ImageSaver.HOME_PATH, FileConstant.CONFIGURE_FOLDER + "/" + APP_CONFIG);
            final InputStream is = new FileInputStream(file);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }

        Optional<String> optional = Optional.ofNullable(json);
        if (optional.isPresent()) {
            return modelMapper.map(objectMapper.readTree(json),ConfigBean.class);
        }
        return null;
    }
}
