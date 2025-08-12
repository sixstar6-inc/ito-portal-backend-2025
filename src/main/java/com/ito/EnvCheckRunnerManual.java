package com.ito;

import com.google.auth.oauth2.GoogleCredentials;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;

@Component
public class EnvCheckRunnerManual {
    public static void main(String[] args) throws IOException {
        String key = System.getenv("GOOGLE_APPLICATION_CREDENTIALS");
        System.out.println("GOOGLE_APPLICATION_CREDENTIALS = " + key);


        GoogleCredentials credentials = GoogleCredentials.getApplicationDefault();
        System.out.println("Credentials class: " + credentials.getClass());

        File f = new File(key);
        System.out.println("파일 존재 여부: " + f.exists());
    }
}