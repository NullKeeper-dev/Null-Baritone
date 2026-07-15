package net.minecraft.util;

import java.util.Objects;

public final class Tuple<A, B> {

    private final A a;
    private final B b;

    public Tuple(A a, B b) {
        this.a = a;
        this.b = b;
    }

    public A getA() {
        return this.a;
    }

    public B getB() {
        return this.b;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tuple<?, ?> tuple)) {
            return false;
        }
        return Objects.equals(this.a, tuple.a) && Objects.equals(this.b, tuple.b);
    }

    @Override
    public int hashCode() {
        return 31 * Objects.hashCode(this.a) + Objects.hashCode(this.b);
    }
}
