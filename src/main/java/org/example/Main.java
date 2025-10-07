package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        String[] imagesLinks = new String[5];
        imagesLinks[0] = "https://instagram.fala2-1.fna.fbcdn.net/v/t51.29350-15/430641211_2666370020188494_7044137172704947394_n.jpg?stp=dst-jpg_e35_tt6&efg=eyJ2ZW5jb2RlX3RhZyI6IkZFRUQuaW1hZ2VfdXJsZ2VuLjE0NDB4MTgwMC5zZHIuZjI5MzUwLmRlZmF1bHRfaW1hZ2UuY2FuYXJ5In0&_nc_ht=instagram.fala2-1.fna.fbcdn.net&_nc_cat=106&_nc_oc=Q6cZ2QEPouk069dZlxAC4yfL_egNKHQO_XGD1sht3LZAFwNSTCdKJCAGWjEU7CAiBaksa0A&_nc_ohc=NwjsLOHbB_wQ7kNvwHxdShN&_nc_gid=r2vja4FZ1gj1F-N4_E0xzA&edm=APoiHPcBAAAA&ccb=7-5&ig_cache_key=MzMxNDg3NzgzOTI5ODQwNTM5OQ%3D%3D.3-ccb7-5&oh=00_AffC0RJGqSWP2o0acxAku72-cI2f3e-lnZ-kswxw4KyMWw&oe=68EAE3F8&_nc_sid=22de04";
        imagesLinks[1] = "https://instagram.fala2-1.fna.fbcdn.net/v/t51.29350-15/395052647_869834701175914_5321539703241897978_n.jpg?stp=dst-jpg_e35_tt6&efg=eyJ2ZW5jb2RlX3RhZyI6IkZFRUQuaW1hZ2VfdXJsZ2VuLjE0NDB4MTgwMC5zZHIuZjI5MzUwLmRlZmF1bHRfaW1hZ2UuYzIifQ&_nc_ht=instagram.fala2-1.fna.fbcdn.net&_nc_cat=110&_nc_oc=Q6cZ2QGfi2-IiQmlDFc5Q_j3UPKs5YU8nxiPrUffZ4zKnzWe08j5yGo86e8Ghx5KAida0Ng&_nc_ohc=XA_F-hJ1Q8QQ7kNvwH4YWDB&_nc_gid=HFyowklmZZIq_g4sDNq_8g&edm=APoiHPcBAAAA&ccb=7-5&ig_cache_key=MzIyMzE0ODczODAwNzAyNDM0NQ%3D%3D.3-ccb7-5&oh=00_AfdZhV7FAWPWvM9CJPoue24l7-QuGPuG8sHM2YQeNc8dxw&oe=68EAD069&_nc_sid=22de04";
        imagesLinks[2] = "https://instagram.fala2-1.fna.fbcdn.net/v/t51.29350-15/386123529_1006152554053172_1347898864589646276_n.jpg?stp=dst-jpg_e35_tt6&efg=eyJ2ZW5jb2RlX3RhZyI6IkZFRUQuaW1hZ2VfdXJsZ2VuLjE0NDB4MTUxNy5zZHIuZjI5MzUwLmRlZmF1bHRfaW1hZ2UuYzIifQ&_nc_ht=instagram.fala2-1.fna.fbcdn.net&_nc_cat=108&_nc_oc=Q6cZ2QH9yO4QL-gPMZ4RZBFal0Dueqgdvv10LMzxsYlNJHA942hxUSZsorwUYRcb4GUGrIk&_nc_ohc=kvH0E9z2hpoQ7kNvwEk80Sz&_nc_gid=mxEQ-kFT5jlYZnGlIYm7Pg&edm=APoiHPcBAAAA&ccb=7-5&ig_cache_key=MzIwNjg5MzU4MjcxNDczMTc3NQ%3D%3D.3-ccb7-5&oh=00_Afe6JCXKvnuWfu2tiB-aoQ6UeXzpRccZxNlYYVjLti0bFg&oe=68EAC127&_nc_sid=22de04";
        imagesLinks[3] = "https://instagram.fala2-1.fna.fbcdn.net/v/t51.29350-15/384774307_1251092798911206_3855166939582973162_n.jpg?stp=dst-jpg_e35_tt6&efg=eyJ2ZW5jb2RlX3RhZyI6IkZFRUQuaW1hZ2VfdXJsZ2VuLjE0NDB4MTgwMC5zZHIuZjI5MzUwLmRlZmF1bHRfaW1hZ2UuYzIifQ&_nc_ht=instagram.fala2-1.fna.fbcdn.net&_nc_cat=106&_nc_oc=Q6cZ2QH9yO4QL-gPMZ4RZBFal0Dueqgdvv10LMzxsYlNJHA942hxUSZsorwUYRcb4GUGrIk&_nc_ohc=OWAK12m6-zEQ7kNvwGln27G&_nc_gid=mxEQ-kFT5jlYZnGlIYm7Pg&edm=APoiHPcBAAAA&ccb=7-5&ig_cache_key=MzIwNDE0MzE2MzkxNTc4NzEyMA%3D%3D.3-ccb7-5&oh=00_AfcOHZdO9BQHSvKh-WqcArJi4Kf7nPfIqp6PuTscuMPHRA&oe=68EAB965&_nc_sid=22de04";
        imagesLinks[4] = "https://instagram.fala2-1.fna.fbcdn.net/v/t51.29350-15/357505797_1040226266880902_5618588558683728196_n.jpg?stp=dst-jpg_e35_tt6&efg=eyJ2ZW5jb2RlX3RhZyI6IkZFRUQuaW1hZ2VfdXJsZ2VuLjE0NDB4MTgwMC5zZHIuZjI5MzUwLmRlZmF1bHRfaW1hZ2UuYzIifQ&_nc_ht=instagram.fala2-1.fna.fbcdn.net&_nc_cat=102&_nc_oc=Q6cZ2QEiqZr71gm29aw2diVvJ2T1XbAVvBvrUtb0YMyugl3f3DVnS6iTjUqFTTHcF05W5mc&_nc_ohc=er9G5bALaucQ7kNvwH2j659&_nc_gid=hjBezgxQsUFHH1WEq9wTPA&edm=APoiHPcBAAAA&ccb=7-5&ig_cache_key=MzEzOTQ4NTQxNjM0MzgzNjUxNA%3D%3D.3-ccb7-5&oh=00_AferIN5VStUkGDDlpUeYTohFdKaaIY7CBEoNoeXKVljSxg&oe=68EADB98&_nc_sid=22de04";

        ExecutorService executor = Executors.newFixedThreadPool(5);
        executor.submit(new FileDownloader(imagesLinks[0], "/home/arthur1820/IdeaProjects/DownloadURLProj/my_image1.jpg"));
        executor.submit(new FileDownloader(imagesLinks[1],"/home/arthur1820/IdeaProjects/DownloadURLProj/my_image2.jpg"));
        executor.submit(new FileDownloader(imagesLinks[2],"/home/arthur1820/IdeaProjects/DownloadURLProj/my_image3.jpg"));
        executor.submit(new FileDownloader(imagesLinks[3],"/home/arthur1820/IdeaProjects/DownloadURLProj/my_image4.jpg"));
        executor.submit(new FileDownloader(imagesLinks[4],"/home/arthur1820/IdeaProjects/DownloadURLProj/my_image5.jpg"));
        executor.awaitTermination(10, TimeUnit.SECONDS);
        executor.shutdownNow();
    }
}
