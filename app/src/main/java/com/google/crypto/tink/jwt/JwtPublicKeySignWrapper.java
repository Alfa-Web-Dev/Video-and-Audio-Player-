package com.google.crypto.tink.jwt;

import com.google.android.gms.cast.MediaTrack;
import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MonitoringClient;
import com.google.crypto.tink.internal.MonitoringUtil;
import com.google.crypto.tink.internal.MutableMonitoringRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.internal.Util;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
class JwtPublicKeySignWrapper implements PrimitiveWrapper<JwtPublicKeySign, JwtPublicKeySign> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JwtPublicKeySignWrapper f39297a = null;

    @Immutable
    private static class WrappedJwtPublicKeySign implements JwtPublicKeySign {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JwtPublicKeySign f39298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f39299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final MonitoringClient.Logger f39300c;

        WrappedJwtPublicKeySign(KeysetHandleInterface r4, PrimitiveWrapper.PrimitiveFactory r5) {
            if (Util.d(r4) == false) goto L13;
            this.f39298a = (JwtPublicKeySign) r5.a(r4.b());
            this.f39299b = r4.b().getId();
            MonitoringAnnotations r6 = (MonitoringAnnotations) r4.c(MonitoringAnnotations.class);
            if (r6 != null) goto L7;
        L10:
            this.f39300c = MonitoringUtil.f39132a;
            return;
        L7:
            if (r6.a() == true) goto L10;
            this.f39300c = MutableMonitoringRegistry.b().a().a(r4, r6, "jwtsign", MediaTrack.ROLE_SIGN);
            return;
        L13:
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }

    static {
        f39297a = new JwtPublicKeySignWrapper();
    }

    JwtPublicKeySignWrapper() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return JwtPublicKeySign.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public /* bridge */ /* synthetic */ Object b(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return d(r3, r4);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class c() {
        return JwtPublicKeySign.class;
    }

    public JwtPublicKeySign d(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return new WrappedJwtPublicKeySign(r3, r4);
    }
}
