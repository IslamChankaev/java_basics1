import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import javax.sound.sampled.Line;
import java.util.ArrayList;
import java.util.List;

public class HTMLParse {
    public List<Station> metro() {
        Document document = Jsoup.parse("code.html");
        ArrayList<Station> stations = new ArrayList<>();


        Elements elements = document.select("div.js-metro-stations");
        elements.forEach(element -> {
            Elements stName = elements.select("span.name");
            boolean hasConnection = hasConnection(element);
            String staName = " ";
            for (Element line1 : stName) {
            staName = line1.text();
            String lineNumber = elements.attr("data-line");
            Station station = new Station(staName);
            station.setNumberLine(lineNumber);
            station.setHasConnection(hasConnection);
            stations.add(station);
            }
        });
       return stations;
    }

    private boolean hasConnection(Element element) {
        Elements icons = element.select("span.t-icon-metroln");
        for (Element icon : icons){
            String title = icon.attr("title");
            if (title != null && !title.isEmpty()){
                return true;
            }
        }
        return false;
    }

}
