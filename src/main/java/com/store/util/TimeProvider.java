package com.store.util;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
// SRP + DRY: centralizes application time handling.
public class TimeProvider {
    private static final ZoneId STORE_ZONE =
            ZoneId.of("Europe/Warsaw");
    public LocalDateTime now() {
        return ZonedDateTime.now(STORE_ZONE)
                .toLocalDateTime();
    }
}