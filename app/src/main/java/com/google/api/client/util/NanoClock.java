package com.google.api.client.util;

/* JADX INFO: loaded from: classes4.dex */
public interface NanoClock {

    /* JADX INFO: renamed from: com.google.api.client.util.NanoClock$1, reason: invalid class name */
    static class AnonymousClass1 implements NanoClock {
        @Override // com.google.api.client.util.NanoClock
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    long nanoTime();
}
