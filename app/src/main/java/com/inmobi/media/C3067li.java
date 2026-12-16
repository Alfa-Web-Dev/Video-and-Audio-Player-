package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3067li {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48686a;

    public C3067li(int r3) {
        this.f48686a = r3;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof C3067li) == true) goto L9;
        return false;
    L9:
        if (this.f48686a == ((C3067li) r4).f48686a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f48686a);
    }

    public final String toString() {
        return "RenderViewTelemetryData(maxTemplateEvents=" + this.f48686a + ")";
    }
}
