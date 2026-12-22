import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String details;

    public Transaction(String details) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        this.details = LocalDateTime.now().format(formatter)
                + " - " + details;
    }

    public String getDetails() {
        return details;
    }
}
