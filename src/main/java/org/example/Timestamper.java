package org.example;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public interface Timestamper {

    Timestamp toTimestamp(LocalDateTime localDateTime);
}
