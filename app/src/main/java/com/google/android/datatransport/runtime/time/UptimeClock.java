package com.google.android.datatransport.runtime.time;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public class UptimeClock implements Clock {
    public UptimeClock() {
    }

    @Override // com.google.android.datatransport.runtime.time.Clock
    public long a() {
        return SystemClock.elapsedRealtime();
    }
}
