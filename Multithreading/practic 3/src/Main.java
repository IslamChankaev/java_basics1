public class Main {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.exit(1);
        }

        String baseUrl = args[0];
        String outputFile = args[1];
        int maxThreads = args.length > 2 ? Integer.parseInt(args[2]) : 10;

        try {
            SiteMapGenerator generator = new SiteMapGenerator(baseUrl, outputFile, maxThreads);
            generator.generateSiteMap();
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

