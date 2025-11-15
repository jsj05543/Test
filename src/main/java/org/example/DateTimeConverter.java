package org.example;

import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;

public final class DateTimeConverter {
    private static final String PATTERN = "yyyy年MM月dd日 (E) HH:mm";
    
    private static final Map<Locale, DateTimeFormatter> FORMATTERS = Map.of(
        Locale.TAIWAN, DateTimeFormatter.ofPattern(PATTERN, Locale.TAIWAN),
        Locale.CHINA, DateTimeFormatter.ofPattern(PATTERN, Locale.CHINA),
        Locale.ENGLISH, DateTimeFormatter.ofPattern(PATTERN, Locale.ENGLISH),
        Locale.KOREA, DateTimeFormatter.ofPattern(PATTERN, Locale.KOREA)
    );
    
    private DateTimeConverter() {
        throw new UnsupportedOperationException("Utility class");
    }
    
    public static DateTimeFormatter getFormatter(Locale locale) {
        return FORMATTERS.getOrDefault(locale, FORMATTERS.get(Locale.ENGLISH));
    }
}
