package com.google.crypto.tink.internal;

import com.google.crypto.tink.KeysetHandleInterface;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class MutableMonitoringRegistry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final MutableMonitoringRegistry f39138b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final DoNothingClient f39139c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f39140a;

    private static class DoNothingClient implements MonitoringClient {
        /* synthetic */ DoNothingClient(i r3) {
            this();
        }

        @Override // com.google.crypto.tink.internal.MonitoringClient
        public MonitoringClient.Logger a(KeysetHandleInterface r3, MonitoringAnnotations r4, String r5, String r6) {
            return MonitoringUtil.f39132a;
        }

        private DoNothingClient() {
        }
    }

    static {
        f39138b = new MutableMonitoringRegistry();
        f39139c = new DoNothingClient(null);
    }

    public MutableMonitoringRegistry() {
        this.f39140a = new AtomicReference();
    }

    public static MutableMonitoringRegistry b() {
        return f39138b;
    }

    public MonitoringClient a() {
        MonitoringClient r3 = (MonitoringClient) this.f39140a.get();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return f39139c;
    }
}
