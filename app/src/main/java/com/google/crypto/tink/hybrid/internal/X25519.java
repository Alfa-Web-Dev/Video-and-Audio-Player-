package com.google.crypto.tink.hybrid.internal;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public interface X25519 {

    public static final class KeyPair {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f39017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f39018b;

        public KeyPair(byte[] r3, byte[] r4) {
            this.f39017a = r3;
            this.f39018b = r4;
        }
    }

    KeyPair a();

    byte[] b(byte[] r3, byte[] r4);
}
