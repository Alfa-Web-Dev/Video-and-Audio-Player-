package com.google.crypto.tink.internal;

import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.annotations.Alpha;

/* JADX INFO: loaded from: classes4.dex */
@Alpha
public interface MonitoringClient {

    public interface Logger {
        default void a() {
        }

        default void b(int r3, long r4) {
        }

        default void c(int r3) {
        }
    }

    Logger a(KeysetHandleInterface r3, MonitoringAnnotations r4, String r5, String r6);
}
