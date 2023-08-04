import core.Line;
import core.Station;
import junit.framework.TestCase;

import java.util.*;

public class RouteCalculatorTest extends TestCase {
    private List<Station> route;
    private StationIndex stationIndex = new StationIndex();
    private List<Station> shortRoute = new ArrayList<>();
    private RouteCalculator routeCalculator = new RouteCalculator(stationIndex);
    private List<Station> stations = new ArrayList<>();
    private List<Station> shortRouteAlongTheLine = new ArrayList<>();
    private List<Station> shortRouteAlongWithOneTransfer = new ArrayList<>();
    private List<Station> shortRouteAlongWithTwoTransfer = new ArrayList<>();


@Override
    protected void setUp() throws Exception {
    route = new ArrayList<>();

        Line line1 = new Line(1, "Line 1");
        Line line2 = new Line(2, "Line 2");
        Line line3 = new Line(3, "Line 3");

        Station station1 = new Station("Станция 1", line1);
        Station station2 = new Station("Станция 2", line1);
        Station station3 = new Station("Станция 3", line1);
        Station station4 = new Station("Станция 4", line2);
        Station station5 = new Station("Станция 5", line2);
        Station station6 = new Station("Станция 6", line2);
        Station station7 = new Station("Станция 7", line3);
        Station station8 = new Station("Станция 8", line3);
        Station station9 = new Station("Станция 9", line3);

        stationIndex.addLine(line1);
        stationIndex.addLine(line2);
        stationIndex.addLine(line3);

        line1.addStation(station1);
        line1.addStation(station2);
        line1.addStation(station3);
        line2.addStation(station4);
        line2.addStation(station5);
        line2.addStation(station6);
        line3.addStation(station7);
        line3.addStation(station8);
        line3.addStation(station9);

        stationIndex.addStation(station1);
        stationIndex.addStation(station2);
        stationIndex.addStation(station3);
        stationIndex.addStation(station4);
        stationIndex.addStation(station5);
        stationIndex.addStation(station6);
        stationIndex.addStation(station7);
        stationIndex.addStation(station8);
        stationIndex.addStation(station9);

        stationIndex.addConnection(Arrays.asList(station2, station4));
        stationIndex.addConnection(Arrays.asList(station5, station8));

        shortRoute.add(station1);
        shortRoute.add(station2);
        shortRoute.add(station3);

        shortRouteAlongTheLine.add(station1);
        shortRouteAlongTheLine.add(station2);
        shortRouteAlongTheLine.add(station3);


        shortRouteAlongWithOneTransfer.add(station1);
        shortRouteAlongWithOneTransfer.add(station2);
        shortRouteAlongWithOneTransfer.add(station4);
        shortRouteAlongWithOneTransfer.add(station5);

        shortRouteAlongWithTwoTransfer.add(station1);
        shortRouteAlongWithTwoTransfer.add(station2);
        shortRouteAlongWithTwoTransfer.add(station4);
        shortRouteAlongWithTwoTransfer.add(station5);
        shortRouteAlongWithTwoTransfer.add(station8);



    }

    public void testCalculateDuration(){
        double actual = RouteCalculator.calculateDuration(shortRouteAlongTheLine);
        double expected = 5.0;
        assertEquals(expected, actual);
    }

    public void testGetShortestCalculate(){
        stations.clear();
        stations = routeCalculator.getShortestRoute(stationIndex.getStation("Станция 1"),
                stationIndex.getStation("Станция 3"));
        assertEquals(stations, shortRouteAlongTheLine);
    }

    public void testGetShortestCalculatorWithOneTransfer(){
        stations.clear();
        stations = routeCalculator.getShortestRoute(stationIndex.getStation("Станция 1"),
                stationIndex.getStation("Станция 5"));
        assertEquals(stations, shortRouteAlongWithOneTransfer);
    }
    public void testGetShortestCalculatorWithTwoTransfer(){
    stations.clear();
    stations = routeCalculator.getShortestRoute((stationIndex.getStation("Станция 1")),
            stationIndex.getStation("Станция 8"));
    assertEquals(stations,shortRouteAlongWithTwoTransfer);
    }
}




