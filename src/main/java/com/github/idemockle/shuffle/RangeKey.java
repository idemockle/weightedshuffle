package com.github.idemockle.shuffle;

import java.util.Comparator;
import java.util.Objects;

class RangeKey implements Comparable<RangeKey> {
    private final double start;
    private final Double end;
    public final boolean isQuery;

    private RangeKey(double start, Double end, boolean isQuery) {
        if (!isQuery && end <= start) {
            throw new RuntimeException("End must come after start");
        }
        this.start = start;
        this.end = end;
        this.isQuery = isQuery;
    }

    public static RangeKey of(double start, double end) {
        return new RangeKey(start, end, false);
    }

    public static RangeKey query(double queryVal) {
        return new RangeKey(queryVal, null, true);
    }

    public double getStart() {
        return start;
    }

    public Double getEnd() {
        return end;
    }

    public boolean isQuery() {
        return isQuery;
    }

    @Override
    public int compareTo(RangeKey o) {
        Objects.requireNonNull(o);

        if (this.isQuery) {
            if (o.isQuery)
                throw new UnsupportedOperationException("Two query RangeKeys cannot be compared");
            else
                return o.compareTo(this);
        }

        if (o.isQuery) {
            if (o.start < start) {
                return -1;
            } else if (o.start >= end) {
                return 1;
            } else {
                return 0;
            }
        } else {
            return Objects.compare(this, o,
                Comparator.comparing(RangeKey::getStart).thenComparing(RangeKey::getEnd));
        }
    }

    @Override
    public boolean equals(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof RangeKey o)
            return this.compareTo(o) == 0;
        return false;
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException();
    }

    @Override
    public String toString() {
        return isQuery
            ? "{" + start + "}"
            : "(" + start + ", " + end + ", total=" + (end - start) + ")";
    }
}
