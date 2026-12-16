package com.google.android.gms.internal.auth;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhs extends zzev implements zzfy {
    private static final zzhs zzb = null;
    private zzez zzd;

    static {
        zzhs r3 = new zzhs();
        zzb = r3;
        zzev.zzk(zzhs.class, r3);
    }

    private zzhs() {
        this.zzd = zzev.zzf();
    }

    static /* synthetic */ zzhs zzo() {
        return zzb;
    }

    public static zzhs zzp(byte[] r3) throws zzfb {
        return (zzhs) zzev.zzd(zzb, r3);
    }

    @Override // com.google.android.gms.internal.auth.zzev
    protected final Object zzn(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzhq r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zzhr(r7);
    L18:
        return new zzhs();
    L20:
        return zzev.zzh(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
    L22:
        return (byte) 1;
    }

    public final List zzq() {
        return this.zzd;
    }
}
