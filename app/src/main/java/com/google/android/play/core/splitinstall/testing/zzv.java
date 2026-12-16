package com.google.android.play.core.splitinstall.testing;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zzv f34833a = null;

    static {
        f34833a = c().e();
    }

    public zzv() {
    }

    static zzu c() {
        zza r3 = new zza();
        r3.b(new HashMap());
        return r3;
    }

    public abstract Integer a();

    public abstract Map b();
}
