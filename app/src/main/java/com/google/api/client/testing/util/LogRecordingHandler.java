package com.google.api.client.testing.util;

import com.google.api.client.util.Beta;
import java.util.List;
import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class LogRecordingHandler extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f35496a;

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord r3) {
        this.f35496a.add(r3);
    }
}
