package com.google.firebase.database.core.utilities;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultClock implements Clock {
    public DefaultClock() {
    }

    @Override // com.google.firebase.database.core.utilities.Clock
    public long millis() {
        return System.currentTimeMillis();
    }
}
