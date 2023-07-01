import com.skillbox.airport.Airport;
import com.skillbox.airport.Flight;
import com.skillbox.airport.Terminal;
import net.sf.saxon.trans.SymbolicName;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        System.out.println(findPlanesLeavingInTheNextTwoHours(Airport.getInstance()));

    }

    public static List<Flight> findPlanesLeavingInTheNextTwoHours(Airport airport) {
        Stream<Terminal> terminalStream = airport.getTerminals().stream();
        Date date = new Date();
        date.setHours((date.getHours()));
        Date date1 = new Date();
        date1.setHours(date1.getHours() + 2);
        List<Flight> flights = terminalStream.map(Terminal::getFlights)
                .flatMap(Collection :: stream)
                .filter(flight -> flight.getType().equals(Flight.Type.DEPARTURE))
                .filter(flight -> flight.getDate().after(date))
                .filter(flight -> flight.getDate().before(date1))
                .collect(Collectors.toList());
        return flights;
    }
}