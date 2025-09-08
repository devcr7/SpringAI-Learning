package dev.devcr7.learning.tools.datetime;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.i18n.LocaleContextHolder;
import java.time.LocalDateTime;

public class DateTimeTools {

    @Tool(description = "Get the current date and time in the user's timezone")
    public String getCurrentDateTime() {
        return LocalDateTime.now().atZone(LocaleContextHolder.getTimeZone().toZoneId()).toString();
    }

    @Tool(description = "Adds a specified number of days to a given date")
    public String addDaysToDate(String date, int days) {
        LocalDateTime givenDate = LocalDateTime.parse(date);
        return givenDate.plusDays(days).toString();
    }
}