package com.google.android.datatransport.runtime.time;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public class TestClock implements Clock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicLong f33376a;

    @Override // com.google.android.datatransport.runtime.time.Clock
    public long a() {
        return this.f33376a.get();
    }
}
