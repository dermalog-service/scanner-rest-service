package com.ba.fingerprint.scannerservice.utils;

import java.net.URL;

public class ViewUtils {


   public static URL getResourceFromDrawable(String name){
      return ViewUtils.class.getResource("/com/ba/fingerprint/drawable/" +name);
   }
}
