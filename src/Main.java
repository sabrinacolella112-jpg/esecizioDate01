import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ZonedDateTime dataEx = OffsetDateTime.parse("2002-03-01T13:00:00Z").toZonedDateTime();
        System.out.println(dataEx);
        String dataString01= dataEx.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT));
        String dataString02= dataEx.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM));
        String dataString03= dataEx.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.FULL));
        System.out.println(dataString01);
        System.out.println(dataString02);
        System.out.println(dataString03);
    }
}