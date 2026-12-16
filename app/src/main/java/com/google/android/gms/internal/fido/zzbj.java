package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbj extends zzbk {
    private final String zza;

    zzbj(String r3) {
        this.zza = r3;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r4) {
        zzbk r5 = (zzbk) r4;
        r5.zza();
        String r3 = this.zza;
        int r6 = r3.length();
        String r7 = ((zzbj) r5).zza;
        if (r6 == r7.length()) goto L7;
        return r3.length() - r7.length();
    L7:
        return r3.compareTo(r7);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (zzbj.class == r4.getClass()) goto L12;
        return false;
    L12:
        return this.zza.equals(((zzbj) r4).zza);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{3, this.zza});
    }

    public final String toString() {
        return "\"" + this.zza + "\"";
    }

    @Override // com.google.android.gms.internal.fido.zzbk
    protected final int zza() {
        return 3;
    }
}
