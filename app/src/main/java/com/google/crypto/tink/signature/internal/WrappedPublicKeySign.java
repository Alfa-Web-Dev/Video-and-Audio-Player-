package com.google.crypto.tink.signature.internal;

import com.google.android.gms.cast.MediaTrack;
import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MonitoringClient;
import com.google.crypto.tink.internal.MonitoringUtil;
import com.google.crypto.tink.internal.MutableMonitoringRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.internal.Util;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class WrappedPublicKeySign {

    private static class PublicKeySignImpl implements PublicKeySign {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final PublicKeySignWithId f41288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MonitoringClient.Logger f41289b;

        PublicKeySignImpl(PublicKeySignWithId r3, MonitoringClient.Logger r4) {
            this.f41288a = r3;
            this.f41289b = r4;
        }

        @Override // com.google.crypto.tink.PublicKeySign
        public byte[] a(byte[] r6) {
            byte[] r3 = this.f41288a.f41290a.a(r6);     // Catch: GeneralSecurityException -> L4
            this.f41289b.b(this.f41288a.f41291b, r6.length);     // Catch: GeneralSecurityException -> L4
            return r3;
        L4:
            e = move-exception;
            this.f41289b.a();
            throw e;
        }
    }

    private static class PublicKeySignWithId {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final PublicKeySign f41290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f41291b;

        PublicKeySignWithId(PublicKeySign r3, int r4) {
            this.f41290a = r3;
            this.f41291b = r4;
        }
    }

    public static PublicKeySign a(KeysetHandleInterface r4, PrimitiveWrapper.PrimitiveFactory r5) {
        if (Util.d(r4) == false) goto L13;
        MonitoringAnnotations r3 = (MonitoringAnnotations) r4.c(MonitoringAnnotations.class);
        if (r3 != null) goto L7;
    L9:
        MonitoringClient.Logger r6 = MonitoringUtil.f39132a;
    L11:
        return new PublicKeySignImpl(new PublicKeySignWithId((PublicKeySign) r5.a(r4.b()), r4.b().getId()), r6);
    L7:
        if (r3.a() == true) goto L9;
        r6 = MutableMonitoringRegistry.b().a().a(r4, r3, "public_key_sign", MediaTrack.ROLE_SIGN);
        goto L11
    L13:
        throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
    }
}
