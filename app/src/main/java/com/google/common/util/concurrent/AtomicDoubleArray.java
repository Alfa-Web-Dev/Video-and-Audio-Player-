package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.primitives.ImmutableLongArray;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class AtomicDoubleArray implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient AtomicLongArray f38086a;

    private void readObject(ObjectInputStream r6) throws IOException, ClassNotFoundException {
        r6.defaultReadObject();
        int r3 = r6.readInt();
        ImmutableLongArray.Builder r4 = ImmutableLongArray.h();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4.a(Double.doubleToRawLongBits(r6.readDouble()));
        r5 = r5 + 1;
        goto L3
    L5:
        this.f38086a = new AtomicLongArray(r4.b().q());
    }

    private void writeObject(ObjectOutputStream r5) throws IOException {
        r5.defaultWriteObject();
        int r3 = d();
        r5.writeInt(r3);
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5.writeDouble(a(r4));
        r4 = r4 + 1;
        goto L3
    }

    public final double a(int r3) {
        return Double.longBitsToDouble(this.f38086a.get(r3));
    }

    public final int d() {
        return this.f38086a.length();
    }

    public String toString() {
        int r3 = d();
        int r4 = r3 - 1;
        if (r4 != (-1)) goto L6;
        return "[]";
    L6:
        StringBuilder r5 = new StringBuilder(r3 * 19);
        r5.append('[');
        int r6 = 0;
    L7:
        r5.append(Double.longBitsToDouble(this.f38086a.get(r6)));
        if (r6 == r4) goto L9;
        r5.append(',');
        r5.append(TokenParser.SP);
        r6 = r6 + 1;
        goto L7
    L9:
        r5.append(']');
        return r5.toString();
    }
}
