package com.google.android.play.core.splitinstall;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final enum zzo extends Enum implements zzg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zzo f34918a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference f34919b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ zzo[] f34920c = null;

    static {
        zzo r3 = new zzo("INSTANCE", 0);
        f34918a = r3;
        f34920c = new zzo[]{r3};
        f34919b = new AtomicReference(null);
    }

    private zzo(String r3, int r4) {
        super("INSTANCE", 0);
    }

    public static zzo[] values() {
        return (zzo[]) f34920c.clone();
    }

    public final void a(zzh r3) {
        f34919b.set(r3);
    }

    @Override // com.google.android.play.core.splitinstall.zzg
    public final zzh zza() {
        return (zzh) f34919b.get();
    }
}
