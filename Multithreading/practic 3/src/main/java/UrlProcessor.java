package main.java;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;

public class UrlProcessor implements Runnable {
    private final String url;
    private final int depth;
    private final SiteMapGenerator siteMapGenerator;

    public UrlProcessor(String url, int depth, SiteMapGenerator siteMapGenerator) {
        this.url = url;
        this.depth = depth;
        this.siteMapGenerator = siteMapGenerator;
    }

    @Override
    public void run() {
        try {
            processUrl();
        } catch (Exception e) {
            System.err.println("️ Ошибка при обработке " + url + ": " + e.getMessage());
        } finally {
            siteMapGenerator.taskCompleted();
        }
    }

    private void processUrl() throws IOException {
        siteMapGenerator.writeUrl(url, depth);

        if (depth >= SiteMapGenerator.MAX_THREADS) return;

        Document doc = Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                .timeout(SiteMapGenerator.TIMEOUT_MS)
                .get();
        Elements links = doc.select("a[href^=/], a[href^=" + SiteMapGenerator.baseUrl + "]");

        for (Element link : links) {
            String childUrl = normalizeUrl(link.absUrl("href"));

            if (SiteMapGenerator.shouldVisit(childUrl, depth + 1)) {
                siteMapGenerator.submitNewTask(childUrl, depth + 1);
            }
        }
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