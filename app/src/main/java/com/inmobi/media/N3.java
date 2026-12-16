package com.inmobi.media;

import com.facebook.internal.AnalyticsEvents;

/* JADX INFO: loaded from: classes5.dex */
public final class N3 extends P3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N3 f47096a = null;

    static {
        f47096a = new N3();
    }

    public N3() {
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof N3) == true) goto L9;
        return false;
    L9:
        return true;
    }

    public final int hashCode() {
        return -632773921;
    }

    public final String toString() {
        return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED;
    }
}
