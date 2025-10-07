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
    public void setUrl(String url) {this.imageUrl = imageUrl;}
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

            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            fileOutputStream.close();
            in.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
