package org.junit.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
class SerializableValueDescription implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f99318a;

    private SerializableValueDescription(Object r3) {
        this.f99318a = String.valueOf(r3);
    }

    static Object a(Object r3) {
        if (r3 != null) goto L4;
        return r3;
    L4:
        if ((r3 instanceof Serializable) == false) goto L7;
        return r3;
    L7:
        return new SerializableValueDescription(r3);
    }

    public String toString() {
        return this.f99318a;
    }
}
