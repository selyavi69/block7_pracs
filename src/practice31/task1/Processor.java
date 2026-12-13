package practice31.task1;

public record Processor(int key, String name, double clock, int cache,
                        double bus, int specInt, int specFp) {
    public Processor {
        if (key <= 0 || key == Integer.MAX_VALUE || name.isBlank() || name.length() > 30
                || name.contains(",") || !(clock > 0) || !Double.isFinite(clock)
                || cache < 0 || cache == Integer.MAX_VALUE || !(bus > 0) || !Double.isFinite(bus)
                || specInt <= 0 || specInt == Integer.MAX_VALUE || specFp <= 0 || specFp == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Проверьте поля записи.");
        }
    }

    public static Processor parse(String line) {
        String[] fields = line.trim().split("\\s*,\\s*", -1);
        if (fields.length != 7) throw new IllegalArgumentException("Нужно семь полей.");
        return new Processor(Integer.parseInt(fields[0]), fields[1], Double.parseDouble(fields[2]),
                Integer.parseInt(fields[3]), Double.parseDouble(fields[4]),
                Integer.parseInt(fields[5]), Integer.parseInt(fields[6]));
    }

    public String fileLine() {
        return key + ", " + name + ", " + clock + ", " + cache + ", " + bus
                + ", " + specInt + ", " + specFp;
    }
}
