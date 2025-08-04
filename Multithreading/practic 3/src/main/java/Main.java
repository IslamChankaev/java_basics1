package main.java;

public class Main {
    public static void main(String[] args) {
        try {
            new SiteMapGenerator().generateSiteMap();
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

