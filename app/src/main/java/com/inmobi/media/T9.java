package com.inmobi.media;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
public final class T9 {
    private final boolean GPID;

    public T9() {
        boolean r3 = false;
        this(r3, 1, null);
    }

    public final boolean a() {
        return this.GPID;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof T9) == true) goto L9;
        return false;
    L9:
        if (this.GPID == ((T9) r4).GPID) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.GPID);
    }

    public final String toString() {
        return "IncludeIdParams(GPID=" + this.GPID + ")";
    }

    public T9(boolean r3) {
        this.GPID = r3;
    }

    public /* synthetic */ T9(boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = true;
    L5:
        this(r3);
    }
}
