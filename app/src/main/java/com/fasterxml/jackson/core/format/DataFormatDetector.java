package com.fasterxml.jackson.core.format;

import com.fasterxml.jackson.core.JsonFactory;

/* JADX INFO: loaded from: classes3.dex */
public class DataFormatDetector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final JsonFactory[] f31876a;

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append('[');
        JsonFactory[] r4 = this.f31876a;
        int r5 = r4.length;
        if (r5 <= 0) goto L7;
        r3.append(r4[0].t());
        int r6 = 1;
    L5:
        if (r6 >= r5) goto L7;
        r3.append(", ");
        r3.append(this.f31876a[r6].t());
        r6 = r6 + 1;
    L7:
        r3.append(']');
        return r3.toString();
    }
}
