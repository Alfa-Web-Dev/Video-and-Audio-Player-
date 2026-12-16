package org.chromium.net.internal.com.google.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzba implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map.Entry f98394a;

    /* synthetic */ zzba(Map.Entry r3, zzaz r4) {
        this.f98394a = r3;
    }

    public final zzbc a() {
        return (zzbc) this.f98394a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f98394a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzbc r3 = (zzbc) this.f98394a.getValue();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.c();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r4) {
        if ((r4 instanceof zzbs) == false) goto L7;
        Map.Entry r3 = this.f98394a;
        zzbs r5 = ((zzbc) r3.getValue()).f98399d;
        r3.setValue(new zzbc((zzbs) r4));
        return r5;
    L7:
        throw new IllegalArgumentException("Lazy field only supports MessageLite values.");
    }
}
