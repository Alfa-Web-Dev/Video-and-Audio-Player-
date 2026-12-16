package com.google.android.play.core.splitinstall;

/* JADX INFO: loaded from: classes4.dex */
public final class zzc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zzac f34897a;

    /* synthetic */ zzc(zzb r3) {
    }

    public final zzc a(zzac r3) {
        this.f34897a = r3;
        return this;
    }

    public final zzp b() {
        zzac r3 = this.f34897a;
        if (r3 == null) goto L7;
        return new zze(r3, null);
    L7:
        throw new IllegalStateException(String.valueOf(zzac.class.getCanonicalName()).concat(" must be set"));
    }
}
