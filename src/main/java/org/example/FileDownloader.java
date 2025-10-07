package org.example;

public class FileDownloader implements Runnable {

    private String url;
    private String dir;

    public FileDownloader(String url, String dir) {
        this.url = url;
        this.dir = dir;
    }

    public String getUrl() {return url;}
    public void setUrl(String url) {this.url = url;}
    public String getDir() {return dir;}
    public void setDir(String dir) {this.dir = dir;}

    @Override
    public void run() {

    }
}
