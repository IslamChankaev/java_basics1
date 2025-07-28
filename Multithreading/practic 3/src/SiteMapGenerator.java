import java.io.*;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class SiteMapGenerator {
    public static final String baseUrl = "https://skillbox.ru";
    public static final String outputFile = "file.txt";
    public static final int MAX_THREADS = 15;
    public static final int MAX_DEPTH = 2;
    public static final int TIMEOUT_MS = 10000;
    public static final Set<String> visitedUrls = ConcurrentHashMap.newKeySet();
    public final ExecutorService executor = Executors.newFixedThreadPool(MAX_THREADS);
    public final AtomicInteger activeTasks = new AtomicInteger(0);
    public final PrintWriter writer;

    public SiteMapGenerator() throws IOException {
        this.writer = new PrintWriter(new FileWriter(outputFile));
        visitedUrls.add(baseUrl);
    }
    public void generateSiteMap() throws InterruptedException {
        System.out.println("🚀 Начинаем сканирование " + baseUrl);
        long startTime = System.currentTimeMillis();
        submitNewTask(baseUrl, 0);
        while (activeTasks.get() > 0) {
            TimeUnit.SECONDS.sleep(1);
        }
        executor.shutdown();
        writer.close();
        long duration = (System.currentTimeMillis() - startTime) / 1000;
        System.out.printf("\n Сканирование завершено за %d сек.\n", duration);
        System.out.printf(" Результаты сохранены в %s\n", outputFile);
        System.out.printf(" Всего страниц: %d\n\n", visitedUrls.size());

        printFileContents();
    }

    private String normalizeUrl(String url) {
        url = url.split("#")[0];
        url = url.split("\\?")[0];
        if (url.endsWith("/")) {
            url = url.substring(0, url.length() - 1);
        }
        return url;
    }


    public void submitNewTask(String url, int depth) {
        activeTasks.incrementAndGet();
        executor.submit(new UrlProcessor(url, depth, this));
    }

    void taskCompleted() {
        activeTasks.decrementAndGet();
    }

    public static boolean shouldVisit(String url, int depth) {
        return depth <= MAX_DEPTH
                && url.startsWith(baseUrl)
                && visitedUrls.add(url);
    }

    private void printFileContents() {
        System.out.println("Содержимое файла " + outputFile + ":");

        try (BufferedReader reader = new BufferedReader(new FileReader(outputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла результатов: " + e.getMessage());
        }

    }

    synchronized void writeUrl(String url, int depth) {
        String indent = "\t".repeat(depth);
        writer.println(indent + url);
    }

}
