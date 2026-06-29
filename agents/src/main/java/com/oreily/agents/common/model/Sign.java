package com.oreily.agents.common.model;

import java.util.Locale;

public enum Sign {
    ARIES,
    TAURUS,
    GEMINI,
    CANCER,
    LEO,
    VIRGO,
    LIBRA,
    SCORPIO,
    SAGITTARIUS,
    CAPRICORN,
    AQUARIUS,
    PISCES;

    public static Sign fromString(String value) {
        return Sign.valueOf(value.trim().toUpperCase(Locale.ROOT));
    }
}
