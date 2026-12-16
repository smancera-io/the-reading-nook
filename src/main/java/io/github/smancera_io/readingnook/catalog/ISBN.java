package io.github.smancera_io.readingnook.catalog;

import java.util.Objects;

public final class ISBN {
    private final String code;

    public ISBN(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("ISBN code cannot be null or blank");
        }
        if (code.length() != 13 || !code.matches("[0-9]+")) {
            throw new IllegalArgumentException("Invalid ISBN '" + code + "': must be exactly 13 digits");
        }
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ISBN isbn = (ISBN) o;
        return Objects.equals(code, isbn.code);
    }

    @Override
    public String toString() {
        return code;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(code);
    }
}
