import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class SiteMapGenerator {
    private final String baseUrl;
    private final String outputFile;
    private final Set<String> visitedUrls = ConcurrentHashMap.newKeySet();
    private final ExecutorService executorService;
    private final AtomicInteger activeTasks = new AtomicInteger(0);
    private final BufferedWriter writer;

    public SiteMapGenerator(String baseUrl, String outputFile, int maxThreads) throws IOException {
        this.baseUrl = normalizeUrl(baseUrl);
        this.outputFile = outputFile;
        this.executorService = Executors.newFixedThreadPool(maxThreads);
        this.writer = new BufferedWriter(new FileWriter(outputFile));
    }
    public void generateSiteMap() throws IOException, InterruptedException {
        visitedUrls.add(baseUrl);
        executorService.submit(new UrlProcessor(baseUrl, 0,this));

        // Ждем завершения всех задач
        while (activeTasks.get() > 0) {
            TimeUnit.SECONDS.sleep(1);
        }

        executorService.shutdown();
        writer.close();
    }

    public synchronized void writeUrlToFile(String url, int depth) throws IOException {
        // Создаем отступ в зависимости от глубины
        String indent = "\t".repeat(depth);
        writer.write(indent + url);
        writer.newLine();
        writer.flush();
    }

    public boolean addVisitedUrl(String url) {
        return visitedUrls.add(url);
    }

    public void incrementActiveTasks() {
        activeTasks.incrementAndGet();
    }

    public void decrementActiveTasks() {
        activeTasks.decrementAndGet();
    }

    public ExecutorService getExecutorService() {
        return executorService;
    }

    public String getBaseUrl() {
        return baseUrl;
    }
    private String normalizeUrl(String url) {
        url = url.split("#")[0];
        url = url.split("\\?")[0];
        if (url.endsWith("/")) {
            url = url.substring(0, url.length() - 1);
        }
        return url;
    }

}
