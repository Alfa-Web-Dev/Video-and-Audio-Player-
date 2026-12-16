package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: loaded from: classes4.dex */
public class SystemCurrentTimeProvider implements CurrentTimeProvider {
    public SystemCurrentTimeProvider() {
    }

    @Override // com.google.firebase.crashlytics.internal.common.CurrentTimeProvider
    public long a() {
        return System.currentTimeMillis();
    }
}
