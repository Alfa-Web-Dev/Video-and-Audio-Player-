package org.chromium.net.internal.com.google.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzcg implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzak f98462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f98463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzcj f98464c;

    zzcg(zzcj r3, zzak r4, Object r5) {
        this.f98464c = r3;
        this.f98462a = r4;
        this.f98463b = r5;
    }

    private static final boolean e(Object r3, Object r4) {
        if (r3 != null) goto L9;
        if (r4 == null) goto L6;
        return false;
    L6:
        return true;
    L9:
        return r3.equals(r4);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r3) {
        zzak r4 = ((zzcg) r3).f98462a;
        return this.f98462a.compareTo(r4);
    }

    public final zzak d() {
        return this.f98462a;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Map.Entry) == true) goto L8;
        return false;
    L8:
        Map.Entry r6 = (Map.Entry) r5;
        if (e(this.f98462a, r6.getKey()) == true) goto L11;
    L13:
        return false;
    L11:
        if (e(this.f98463b, r6.getValue()) == false) goto L13;
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f98462a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f98463b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        zzak r3 = this.f98462a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        Object r6 = this.f98463b;
        if (r6 == null) goto L11;
        r4 = r6.hashCode();
    L11:
        return r5 ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r3) {
        zzcj.d(this.f98464c);
        Object r4 = this.f98463b;
        this.f98463b = r3;
        return r4;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f98462a);
        r3.append('=');
        r3.append(this.f98463b);
        return r3.toString();
    }
}
