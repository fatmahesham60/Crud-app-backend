package com.example.crud_form.util;

import java.util.Map;

import static java.util.Map.entry;

public final class CountryCodeResolver {

    private static final Map<String, String> COUNTRY_CODES = Map.ofEntries(
            entry("Egypt", "EGY"),
            entry("France", "FRA"),
            entry("Spain", "ESP"),
            entry("Saudi Arabia", "SAU"),
            entry("United Arab Emirates", "UAE"),
            entry("Germany", "GER"),
            entry("Italy", "ITA"),
            entry("United Kingdom", "GBR"),
            entry("United States", "USA"),
            entry("Morocco", "MAR"),
            entry("Romania", "ROU"),
            entry("Belgium", "BEL")
    );

    private static final String DEFAULT_CODE = "OTH";

    private CountryCodeResolver() {
    }

    public static String resolve(String country) {
        return COUNTRY_CODES.getOrDefault(country, DEFAULT_CODE);
    }
}
