package com.google.crypto.tink.daead;

import com.google.crypto.tink.internal.TinkBugException;

/* JADX INFO: loaded from: classes4.dex */
public final class PredefinedDeterministicAeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AesSivParameters f38814a = null;

    static {
        f38814a = (AesSivParameters) TinkBugException.a(new o());
    }

    public static /* synthetic */ AesSivParameters a() {
        return AesSivParameters.b().b(64).c(AesSivParameters.Variant.f38801b).a();
    }
}
