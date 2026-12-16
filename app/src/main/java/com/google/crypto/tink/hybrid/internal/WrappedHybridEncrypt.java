package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MonitoringClient;
import com.google.crypto.tink.internal.MonitoringUtil;
import com.google.crypto.tink.internal.MutableMonitoringRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.internal.Util;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class WrappedHybridEncrypt {

    private static class HybridEncryptWithId {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final HybridEncrypt f39013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f39014b;

        HybridEncryptWithId(HybridEncrypt r3, int r4) {
            this.f39013a = r3;
            this.f39014b = r4;
        }
    }

    private static class WrappedHybridEncryptImpl implements HybridEncrypt {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HybridEncryptWithId f39015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MonitoringClient.Logger f39016b;

        WrappedHybridEncryptImpl(HybridEncryptWithId r3, MonitoringClient.Logger r4) {
            this.f39015a = r3;
            this.f39016b = r4;
        }

        @Override // com.google.crypto.tink.HybridEncrypt
        public byte[] a(byte[] r5, byte[] r6) {
            HybridEncrypt r3 = this.f39015a.f39013a;
            if (r3 != null) goto L11;
            this.f39016b.a();
            throw new GeneralSecurityException("keyset without primary key");
        L11:
            byte[] r7 = r3.a(r5, r6);     // Catch: GeneralSecurityException -> L6
            this.f39016b.b(this.f39015a.f39014b, r5.length);     // Catch: GeneralSecurityException -> L6
            return r7;
        L6:
            e = move-exception;
            this.f39016b.a();
            throw e;
        }
    }

    public static HybridEncrypt a(KeysetHandleInterface r4, PrimitiveWrapper.PrimitiveFactory r5) {
        if (Util.d(r4) == false) goto L13;
        MonitoringAnnotations r3 = (MonitoringAnnotations) r4.c(MonitoringAnnotations.class);
        if (r3 != null) goto L7;
    L9:
        MonitoringClient.Logger r6 = MonitoringUtil.f39132a;
    L10:
        KeysetHandleInterface.Entry r7 = r4.b();
        return new WrappedHybridEncryptImpl(new HybridEncryptWithId((HybridEncrypt) r5.a(r7), r7.getId()), r6);
    L7:
        if (r3.a() == true) goto L9;
        r6 = MutableMonitoringRegistry.b().a().a(r4, r3, "hybrid_encrypt", "encrypt");
        goto L10
    L13:
        throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
    }
}
