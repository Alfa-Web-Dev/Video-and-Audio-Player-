package com.google.firebase.database.core.utilities;

/* JADX INFO: loaded from: classes4.dex */
public class OffsetClock implements Clock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Clock f43497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f43498b;

    public OffsetClock(Clock r3, long r4) {
        this.f43497a = r3;
        this.f43498b = r4;
    }

    public void a(long r3) {
        this.f43498b = r3;
    }

    @Override // com.google.firebase.database.core.utilities.Clock
    public long millis() {
        return this.f43497a.millis() + this.f43498b;
    }
}
