package com.google.api.client.util;

import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class LoggingStreamingContent implements StreamingContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StreamingContent f35593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Level f35595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Logger f35596d;

    public LoggingStreamingContent(StreamingContent r3, Logger r4, Level r5, int r6) {
        this.f35593a = r3;
        this.f35596d = r4;
        this.f35595c = r5;
        this.f35594b = r6;
    }

    @Override // com.google.api.client.util.StreamingContent
    public void writeTo(OutputStream r5) {
        LoggingOutputStream r3 = new LoggingOutputStream(r5, this.f35596d, this.f35595c, this.f35594b);
        this.f35593a.writeTo(r3);     // Catch: Throwable -> L6
        r3.d().close();
        r5.flush();
        return;
    L6:
        th = move-exception;
        r3.d().close();
        throw th;
    }
}
