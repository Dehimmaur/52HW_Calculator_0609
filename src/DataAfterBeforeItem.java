import view.InputOutput;
import view.Item;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DataAfterBeforeItem implements Item {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private final InputOutput inOut;

    public DataAfterBeforeItem(InputOutput inOut) {
        this.inOut = inOut;
    }

    @Override
    public String displayedName() {
        return "Date after/before N days";
    }

    @Override
    public void perform() {
        LocalDate date = inputDate("Enter date (dd.MM.yyyy): ");
        if (date == null) return;

        Integer days = inOut.inputInteger("Enter number of days: ");
        if (days == null) return;

        String choice = inOut.inputString("Enter 'after' or 'before': ");
        if (choice == null) return;

        LocalDate result;
        if ("after".equalsIgnoreCase(choice)) {
            result = date.plusDays(days);
        } else if ("before".equalsIgnoreCase(choice)) {
            result = date.minusDays(days);
        } else {
            inOut.outputLine("Invalid input. Please type 'after' or 'before'.");
            return;
        }

        inOut.outputLine("Resulting date: " + result.format(FORMATTER));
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