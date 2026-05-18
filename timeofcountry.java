import java.time.LocalTime;
import java.time.ZoneId;
import java.time.*;

public class timeofcountry {
    public static void main(String[] args) {
        LocalTime sc = LocalTime.now(ZoneId.of("America/Cuiaba"));
        System.out.println(sc);
        for (String i : ZoneId.getAvailableZoneIds()) {
            System.out.println(i);
        }

    }
}

