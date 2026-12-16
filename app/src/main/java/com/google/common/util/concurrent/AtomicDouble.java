package com.google.common.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public class AtomicDouble extends Number implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient AtomicLong f38085a;

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        this.f38085a = new AtomicLong();
        f(r3.readDouble());
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.defaultWriteObject();
        r3.writeDouble(d());
    }

    public final double d() {
        return Double.longBitsToDouble(this.f38085a.get());
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return d();
    }

    public final void f(double r3) {
        long r4 = Double.doubleToRawLongBits(r3);
        this.f38085a.set(r4);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) d();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) d();
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) d();
    }

    public String toString() {
        return Double.toString(d());
    }
}
