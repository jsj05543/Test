package org.example;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateTimeConverter {

    static Locale taiwanLocale = Locale.TAIWAN;
    static Locale chinaLocale = Locale.CHINA;
    static Locale englishLocale = Locale.ENGLISH;
    static Locale koreaLocale = Locale.KOREA;

    static String pattern = "yyyy年MM月dd日 (E) hh:mm";

    static DateTimeFormatter taiwanFormatter = DateTimeFormatter.ofPattern(pattern, taiwanLocale);
    static DateTimeFormatter chinaFormatter = DateTimeFormatter.ofPattern(pattern, chinaLocale);
    static DateTimeFormatter englishFormatter = DateTimeFormatter.ofPattern(pattern, englishLocale);
    static DateTimeFormatter koreaFormatter = DateTimeFormatter.ofPattern(pattern, koreaLocale);
}
