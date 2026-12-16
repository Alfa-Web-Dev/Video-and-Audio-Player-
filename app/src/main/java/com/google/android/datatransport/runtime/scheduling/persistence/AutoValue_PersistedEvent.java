package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_PersistedEvent extends PersistedEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TransportContext f33306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventInternal f33307c;

    AutoValue_PersistedEvent(long r3, TransportContext r4, EventInternal r5) {
        this.f33305a = r3;
        if (r4 == null) goto L11;
        this.f33306b = r4;
        if (r5 == null) goto L9;
        this.f33307c = r5;
        return;
    L9:
        throw new NullPointerException("Null event");
    L11:
        throw new NullPointerException("Null transportContext");
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    public EventInternal b() {
        return this.f33307c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    public long c() {
        return this.f33305a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    public TransportContext d() {
        return this.f33306b;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof PersistedEvent) == false) goto L14;
        PersistedEvent r9 = (PersistedEvent) r8;
        if (this.f33305a != r9.c()) goto L14;
        if (this.f33306b.equals(r9.d()) == false) goto L14;
        if (this.f33307c.equals(r9.b()) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        long r3 = this.f33305a;
        return ((((((int) (r3 ^ (r3 >>> 32))) ^ 1000003) * 1000003) ^ this.f33306b.hashCode()) * 1000003) ^ this.f33307c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f33305a + ", transportContext=" + this.f33306b + ", event=" + this.f33307c + "}";
    }
}
