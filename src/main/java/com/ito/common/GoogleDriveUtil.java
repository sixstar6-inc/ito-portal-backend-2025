package com.ito.common;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.StringUtils;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GoogleDriveUtil {

    private final static String THUMBNAIL ="https://drive.google.com/thumbnail?authuser=0&sz=w320&id=";
    public static String generateThumbnailUrl(String url) {
        if(Objects.isNull(url) || !url.contains("google.com"))
            return "-";
        String documentId = extractDocumentId(url);
        if (documentId != null) {
            return THUMBNAIL + documentId;
        } else {
            return "-";
        }
    }
    public static String extractDocumentId(String url) {

        if(!StringUtils.hasText(url))
            throw new IllegalArgumentException("url is empty");

        String regex = "[-\\w]{25,}"; //-, _, 알파벳 대소문자 25자리 이상 포함
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(url);

        if (matcher.find()) {
            return matcher.group();
        } else {
            return null;
        }
    }

    public static String loadText(String docId) throws Exception {

        GoogleCredentials credentials = GoogleCredentials
                .fromStream(new ClassPathResource("data/copper-sol-464505-d2-0e787f04d032.json").getInputStream())
                .createScoped(List.of("https://www.googleapis.com/auth/drive.readonly"));

        Drive driveService = new Drive.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(credentials))
                .setApplicationName("itoManager")
                .build();

        File file = driveService.files().get(docId).setFields("mimeType").execute();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        if (file.getMimeType().equals("application/vnd.google-apps.document")) {
            // Google Docs인 경우
            driveService.files()
                    .export(docId, "text/plain")
                    .executeMediaAndDownloadTo(outputStream);
        } else {
            // 일반 파일인 경우
            driveService.files()
                    .get(docId)
                    .executeMediaAndDownloadTo(outputStream);
        }

        String content = outputStream.toString(StandardCharsets.UTF_8);
        return content;
    }
//    public static void main(String[] args) {
//        String url1 = "https://drive.google.com/file/d/1aBcD3eFgHiJ4kLmN5oPqrStUVwXyZ/view";
//        String url2 = "https://drive.google.com/open?id=1aBcD3eFgHiJ4kLmN5oPqrStUVwXyZ";
//        String url3 = "https://docs.google.com/document/d/1aBcD3eFgHiJ4kLmN5oPqrStUVwXyZ/edit";
//        String url4 = "https://www.idblife.com/document/d/fdfskdfjldsjflskdjflsdfjdlsfjljsfljksdl";
//        System.out.println("Extracted ID (URL 1): " + generateThumbnailUrl(url1));
//        System.out.println("Extracted ID (URL 2): " + generateThumbnailUrl(url2));
//        System.out.println("Extracted ID (URL 3): " + generateThumbnailUrl(url3));
//        System.out.println("Extracted ID (URL 4): " + generateThumbnailUrl(url4));
//    }

}
