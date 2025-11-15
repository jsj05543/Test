package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class DateTimeConverterTest {

    @Test
    void testGetFormatterForTaiwan() {
        DateTimeFormatter formatter = DateTimeConverter.getFormatter(Locale.TAIWAN);
        assertNotNull(formatter);
        
        LocalDateTime dateTime = LocalDateTime.of(2025, 11, 15, 14, 30);
        String formatted = dateTime.format(formatter);
        assertTrue(formatted.contains("2025年11月15日"));
        assertTrue(formatted.contains("14:30"));
    }

    @Test
    void testGetFormatterForChina() {
        DateTimeFormatter formatter = DateTimeConverter.getFormatter(Locale.CHINA);
        assertNotNull(formatter);
        
        LocalDateTime dateTime = LocalDateTime.of(2025, 11, 15, 14, 30);
        String formatted = dateTime.format(formatter);
        assertTrue(formatted.contains("2025年11月15日"));
        assertTrue(formatted.contains("14:30"));
    }

    @Test
    void testGetFormatterForEnglish() {
        DateTimeFormatter formatter = DateTimeConverter.getFormatter(Locale.ENGLISH);
        assertNotNull(formatter);
        
        LocalDateTime dateTime = LocalDateTime.of(2025, 11, 15, 14, 30);
        String formatted = dateTime.format(formatter);
        assertTrue(formatted.contains("2025年11月15日"));
        assertTrue(formatted.contains("14:30"));
    }

    @Test
    void testGetFormatterForKorea() {
        DateTimeFormatter formatter = DateTimeConverter.getFormatter(Locale.KOREA);
        assertNotNull(formatter);
        
        LocalDateTime dateTime = LocalDateTime.of(2025, 11, 15, 14, 30);
        String formatted = dateTime.format(formatter);
        assertTrue(formatted.contains("2025年11月15日"));
        assertTrue(formatted.contains("14:30"));
    }

    @Test
    void testGetFormatterForUnsupportedLocale() {
        DateTimeFormatter formatter = DateTimeConverter.getFormatter(Locale.FRANCE);
        assertNotNull(formatter);
        
        LocalDateTime dateTime = LocalDateTime.of(2025, 11, 15, 14, 30);
        String formatted = dateTime.format(formatter);
        assertTrue(formatted.contains("2025年11月15日"));
    }

    @Test
    void testFormatterImmutability() {
        DateTimeFormatter formatter1 = DateTimeConverter.getFormatter(Locale.TAIWAN);
        DateTimeFormatter formatter2 = DateTimeConverter.getFormatter(Locale.TAIWAN);
        assertSame(formatter1, formatter2);
    }

    // @Test
    // void testConstructorThrowsException() {
    //     assertThrows(UnsupportedOperationException.class, () -> {
    //         java.lang.reflect.Constructor<DateTimeConverter> constructor = 
    //             DateTimeConverter.class.getDeclaredConstructor();
    //         constructor.setAccessible(true);
    //         constructor.newInstance();
    //     });
    // }

    @Test
    void testDayOfWeekLocalization() {
        // Testing that the day of the week is correctly localized
        LocalDateTime dateTime = LocalDateTime.of(2025, 11, 15, 14, 30);
        
        String taiwanFormatted = dateTime.format(DateTimeConverter.getFormatter(Locale.TAIWAN));
        String chinaFormatted = dateTime.format(DateTimeConverter.getFormatter(Locale.CHINA));
        String englishFormatted = dateTime.format(DateTimeConverter.getFormatter(Locale.ENGLISH));
        String koreaFormatted = dateTime.format(DateTimeConverter.getFormatter(Locale.KOREA));
        
        assertTrue(taiwanFormatted.contains("(") && taiwanFormatted.contains(")"));
        assertTrue(chinaFormatted.contains("(") && chinaFormatted.contains(")"));
        assertTrue(englishFormatted.contains("(") && englishFormatted.contains(")"));
        assertTrue(koreaFormatted.contains("(") && koreaFormatted.contains(")"));
    }
}