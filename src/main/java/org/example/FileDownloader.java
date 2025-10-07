package org.example;

import java.net.*;
import java.io.*;

public class FileDownloader implements Runnable {

    private String imageUrl;
    private String dir;

    public FileDownloader(String imageUrl, String dir) {
        this.imageUrl = imageUrl;
        this.dir = dir;
    }

    public String getUrl() {return imageUrl;}
    public void setUrl(String imageUrl) {this.imageUrl = imageUrl;}
    public String getDir() {return dir;}
    public void setDir(String dir) {this.dir = dir;}

    @Override
    public void run() {
        try{
            URL url = new URL(imageUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.connect();
            InputStream in = connection.getInputStream();

            FileOutputStream fileOutputStream = new FileOutputStream(dir);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                bufferedOutputStream.write(buffer, 0, bytesRead);
            }

            System.out.println("thread number " +  Thread.currentThread().getId() + " is running");

            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            fileOutputStream.close();
            in.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

//здесь улучшенный и исправленный жптшкой вариант

//package org.example;
//
//import java.net.*;
//        import java.io.*;
//        import java.nio.file.*;
//
//public class FileDownloader implements Runnable {
//
//    private String imageUrl;
//    private String filePath; // более точное имя
//
//    public FileDownloader(String imageUrl, String filePath) {
//        this.imageUrl = imageUrl;
//        this.filePath = filePath;
//    }
//
//    public String getUrl() { return imageUrl; }
//    public void setUrl(String url) { this.imageUrl = url; } // исправлено
//    public String getFilePath() { return filePath; }
//    public void setFilePath(String filePath) { this.filePath = filePath; }
//
//    @Override
//    public void run() {
//        HttpURLConnection connection = null;
//        try {
//            URL url = new URL(imageUrl);
//            connection = (HttpURLConnection) url.openConnection();
//            connection.setRequestMethod("GET");
//            connection.setConnectTimeout(15_000); // 15s
//            connection.setReadTimeout(30_000);    // 30s
//            connection.setInstanceFollowRedirects(true);
//            connection.setRequestProperty("User-Agent", "JavaFileDownloader/1.0");
//            connection.connect();
//
//            int code = connection.getResponseCode();
//            if (code >= 400) {
//                // Можно прочитать error stream для детальной причины
//                InputStream err = connection.getErrorStream();
//                String errMsg = err != null ? new String(err.readAllBytes()) : "";
//                throw new IOException("HTTP " + code + ": " + errMsg);
//            }
//
//            // Убедиться, что директория для файла существует
//            Path target = Paths.get(filePath);
//            Files.createDirectories(target.getParent());
//
//            try (InputStream in = connection.getInputStream();
//                 OutputStream out = Files.newOutputStream(target, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
//
//                byte[] buffer = new byte[8192];
//                int n;
//                while ((n = in.read(buffer)) != -1) {
//                    out.write(buffer, 0, n);
//                }
//                out.flush();
//            }
//
//            System.out.println("Thread " + Thread.currentThread().getId() + " finished: " + imageUrl);
//
//        } catch (Exception e) {
//            System.err.println("Failed to download " + imageUrl + ": " + e.getMessage());
//            e.printStackTrace();
//        } finally {
//            if (connection != null) connection.disconnect();
//        }
//    }
//}

