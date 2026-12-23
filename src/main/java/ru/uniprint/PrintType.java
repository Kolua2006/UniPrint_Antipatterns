package ru.uniprint;

public enum PrintType {
    BW(5),
    COLOR(15),
    WIDE(50);

    private final int ratePerPage;

    PrintType(int ratePerPage) { this.ratePerPage = ratePerPage; }

    public int ratePerPage() { return ratePerPage; }

    public static PrintType parse(String raw) {
        if (raw == null) throw new IllegalArgumentException("print type is null");
        for (PrintType t : values()) if (t.name().equals(raw)) return t;
        throw new IllegalArgumentException("unknown print type: " + raw);
    }
}


