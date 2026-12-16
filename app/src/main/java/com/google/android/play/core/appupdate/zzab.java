package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes4.dex */
public final class zzab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zzi f34258a;

    /* synthetic */ zzab(zzaa r3) {
    }

    public final zza a() {
        zzi r3 = this.f34258a;
        if (r3 == null) goto L7;
        return new zzz(r3, null);
    L7:
        throw new IllegalStateException(String.valueOf(zzi.class.getCanonicalName()).concat(" must be set"));
    }

    public final zzab b(zzi r3) {
        this.f34258a = r3;
        return this;
    }
}
