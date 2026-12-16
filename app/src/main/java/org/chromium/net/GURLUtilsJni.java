package org.chromium.net;

import internal.J.N;

/* JADX INFO: loaded from: classes7.dex */
public class GURLUtilsJni implements GURLUtils.Natives {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static internal.org.jni_zero.zza sOverride;

    static {
    }

    public GURLUtilsJni() {
    }

    public static GURLUtils.Natives get() {
        internal.org.jni_zero.zza r3 = sOverride;
        if (r3 == null) goto L9;
        Object r4 = r3.f82402a;
        if (r4 == null) goto L9;
        return (GURLUtils.Natives) r4;
    L9:
        return new GURLUtilsJni();
    }

    public static void setInstanceForTesting(GURLUtils.Natives r3) {
        if (sOverride != null) goto L5;
        sOverride = internal.org.jni_zero.zza.a();
    L5:
        sOverride.f82402a = r3;
    }

    @Override // org.chromium.net.GURLUtils.Natives
    public String getOrigin(String r3) {
        return (String) N.MpCt7siL(r3);
    }
}
