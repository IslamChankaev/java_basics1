import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class UrlProcessor implements Runnable {
    private final String url;
    private final int depth;
    private final SiteMapGenerator siteMapGenerator;

    public UrlProcessor(String url, int depth, SiteMapGenerator siteMapGenerator) {
        this.url = "https://lenta.ru";
        this.depth = depth;
        this.siteMapGenerator = siteMapGenerator;
        siteMapGenerator.incrementActiveTasks();
    }

    @Override
    public void run() {
        try {
            processUrl();
        } catch (IOException e) {

        } finally {
            siteMapGenerator.decrementActiveTasks();
        }
    }

    private void processUrl() throws IOException {
        Document doc;
        try {
            doc = Jsoup.connect(url)
                    .timeout(10000)
                    .get();
        } catch (IOException e) {
            siteMapGenerator.writeUrlToFile(url, depth);
            return;
        }
        Elements links = doc.select("a[href]");
        Set<String> childUrls = new HashSet<>();
        for (Element link : links) {
            String childUrl = link.absUrl("href");
            childUrl = normalizeUrl(childUrl);
            if (childUrl.startsWith(siteMapGenerator.getBaseUrl())) {
                if (siteMapGenerator.addVisitedUrl(childUrl)) {
                    childUrls.add(childUrl);
                }
            }
        }
        siteMapGenerator.writeUrlToFile(url, depth);
        for (String childUrl : childUrls) {
            siteMapGenerator.getExecutorService().submit(new UrlProcessor(childUrl, depth + 1, siteMapGenerator));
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