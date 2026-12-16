package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class PersistedEvent {
    public PersistedEvent() {
    }

    public static PersistedEvent a(long r3, TransportContext r4, EventInternal r5) {
        return new AutoValue_PersistedEvent(r3, r4, r5);
    }

    public abstract EventInternal b();

    public abstract long c();

    public abstract TransportContext d();
}
