package com.oreily.agents.common.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public final class ResourceTextLoader {

    private ResourceTextLoader() {
    }

    public static String loadFromResource(String resourcePath) {
        Objects.requireNonNull(resourcePath, "resourcePath must not be null");

        String normalizedPath = resourcePath.startsWith("/") ? resourcePath.substring(1) : resourcePath;
        InputStream inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(normalizedPath);
        if (inputStream == null) {
            throw new IllegalArgumentException("Resource not found: " + resourcePath);
        }

        try (InputStream in = inputStream) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed reading resource: " + resourcePath, e);
        }
    }
}
