package com.google.api.client.util;

/* JADX INFO: loaded from: classes4.dex */
public interface Clock {

    /* JADX INFO: renamed from: com.google.api.client.util.Clock$1, reason: invalid class name */
    static class AnonymousClass1 implements Clock {
        @Override // com.google.api.client.util.Clock
        public long currentTimeMillis() {
            return System.currentTimeMillis();
        }
    }

    long currentTimeMillis();
}
