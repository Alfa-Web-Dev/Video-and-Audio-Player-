package com.google.api.client.util;

/* JADX INFO: loaded from: classes4.dex */
public interface BackOff {

    /* JADX INFO: renamed from: com.google.api.client.util.BackOff$1, reason: invalid class name */
    static class AnonymousClass1 implements BackOff {
        @Override // com.google.api.client.util.BackOff
        public long a() {
            return 0;
        }

        @Override // com.google.api.client.util.BackOff
        public void reset() {
        }
    }

    /* JADX INFO: renamed from: com.google.api.client.util.BackOff$2, reason: invalid class name */
    static class AnonymousClass2 implements BackOff {
        @Override // com.google.api.client.util.BackOff
        public long a() {
            return -1;
        }

        @Override // com.google.api.client.util.BackOff
        public void reset() {
        }
    }

    long a();

    void reset();
}
