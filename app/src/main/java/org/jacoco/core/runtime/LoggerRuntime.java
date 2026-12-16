package org.jacoco.core.runtime;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public class LoggerRuntime extends AbstractRuntime {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f98950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Logger f98951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f98952e;

    /* JADX INFO: renamed from: org.jacoco.core.runtime.LoggerRuntime$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class RuntimeHandler extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LoggerRuntime f98953a;

        @Override // java.util.logging.Handler
        public void close() {
            LoggerRuntime.c(this.f98953a).addHandler(LoggerRuntime.b(this.f98953a));
        }

        @Override // java.util.logging.Handler
        public void flush() {
        }

        @Override // java.util.logging.Handler
        public void publish(LogRecord r3) {
            if (LoggerRuntime.a(this.f98953a).equals(r3.getMessage()) == false) goto L6;
            this.f98953a.f98940a.b(r3.getParameters());
            return;
        }
    }

    static /* synthetic */ String a(LoggerRuntime r3) {
        return r3.f98950c;
    }

    static /* synthetic */ Handler b(LoggerRuntime r3) {
        return r3.f98952e;
    }

    static /* synthetic */ Logger c(LoggerRuntime r3) {
        return r3.f98951d;
    }
}
