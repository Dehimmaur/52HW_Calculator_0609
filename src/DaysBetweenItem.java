import view.InputOutput;
import view.Item;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class DaysBetweenItem implements Item {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private final InputOutput inOut;

    public DaysBetweenItem(InputOutput inOut) {
        this.inOut = inOut;
    }

    @Override
    public String displayedName() {
        return "Days between two dates";
    }

    @Override
    public void perform() {
        LocalDate firstDate = inputDate("Enter first date (dd.MM.yyyy): ");
        if (firstDate == null) return;

        LocalDate secondDate = inputDate("Enter second date (dd.MM.yyyy): ");
        if (secondDate == null) return;

        long days = ChronoUnit.DAYS.between(firstDate, secondDate);
        inOut.outputLine("Days between: " + Math.abs(days));
    }

    private LocalDate inputDate(String prompt) {
        String input = inOut.inputString(prompt);
        if (input == null) return null;
        try {
            return LocalDate.parse(input, FORMATTER);
        } catch (DateTimeParseException e) {
            inOut.outputLine("Wrong date format. Please use dd.MM.yyyy");
            return null;
        }
    }
}