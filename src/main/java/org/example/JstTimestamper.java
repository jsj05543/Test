package org.example;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

public class JstTimestamper implements Timestamper{

    private static final ZoneId zoneId = ZoneId.of(ZoneId.SHORT_IDS.get("JST"));
    @Override
    public Timestamp toTimestamp(LocalDateTime localDateTime) {
        Instant time = localDateTime.atZone(zoneId).toInstant();
        System.out.println("JstTimestamper");
        return Timestamp.from(time);
    }
}
