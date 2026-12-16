package com.google.crypto.tink.jwt;

import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MonitoringClient;
import com.google.crypto.tink.internal.MonitoringUtil;
import com.google.crypto.tink.internal.MutableMonitoringRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.errorprone.annotations.Immutable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class JwtPublicKeyVerifyWrapper implements PrimitiveWrapper<JwtPublicKeyVerify, JwtPublicKeyVerify> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JwtPublicKeyVerifyWrapper f39301a = null;

    private static class JwtPublicKeyVerifyWithId {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final JwtPublicKeyVerify f39302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f39303b;

        JwtPublicKeyVerifyWithId(JwtPublicKeyVerify r3, int r4) {
            this.f39302a = r3;
            this.f39303b = r4;
        }
    }

    @Immutable
    private static class WrappedJwtPublicKeyVerify implements JwtPublicKeyVerify {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MonitoringClient.Logger f39304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f39305b;

        WrappedJwtPublicKeyVerify(MonitoringClient.Logger r3, List r4) {
            this.f39304a = r3;
            this.f39305b = r4;
        }
    }

    static {
        f39301a = new JwtPublicKeyVerifyWrapper();
    }

    JwtPublicKeyVerifyWrapper() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return JwtPublicKeyVerify.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public /* bridge */ /* synthetic */ Object b(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return d(r3, r4);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class c() {
        return JwtPublicKeyVerify.class;
    }

    public JwtPublicKeyVerify d(KeysetHandleInterface r6, PrimitiveWrapper.PrimitiveFactory r7) {
        ArrayList r3 = new ArrayList(r6.size());
        int r4 = 0;
    L4:
        if (r4 >= r6.size()) goto L9;
        KeysetHandleInterface.Entry r5 = r6.a(r4);
        if (r5.getStatus().equals(KeyStatus.f38391b) == false) goto L8;
        r3.add(new JwtPublicKeyVerifyWithId((JwtPublicKeyVerify) r7.a(r5), r5.getId()));
    L8:
        r4 = r4 + 1;
        goto L4
    L9:
        MonitoringAnnotations r8 = (MonitoringAnnotations) r6.c(MonitoringAnnotations.class);
        if (r8 != null) goto L12;
    L14:
        MonitoringClient.Logger r9 = MonitoringUtil.f39132a;
    L16:
        return new WrappedJwtPublicKeyVerify(r9, r3);
    L12:
        if (r8.a() == true) goto L14;
        r9 = MutableMonitoringRegistry.b().a().a(r6, r8, "jwtverify", "verify");
        goto L16
    }
}
