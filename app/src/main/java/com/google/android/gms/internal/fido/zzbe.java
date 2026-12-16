package com.google.android.gms.internal.fido;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.math.RoundingMode;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzbe extends zzbf {
    final zzbb zzb;

    @CheckForNull
    final Character zzc;

    zzbe(zzbb r3, @CheckForNull Character r4) {
        this.zzb = r3;
        if (r4 != null) goto L5;
    L9:
        this.zzc = r4;
        return;
    L5:
        if (r3.zzb('=') == false) goto L9;
        throw new IllegalArgumentException(zzan.zza("Padding character %s was already in alphabet", new Object[]{r4}));
    }

    public final boolean equals(@CheckForNull Object r4) {
        if ((r4 instanceof zzbe) == false) goto L13;
        zzbe r5 = (zzbe) r4;
        if (this.zzb.equals(r5.zzb) == false) goto L13;
        Character r3 = this.zzc;
        Character r6 = r5.zzc;
        if (r3 == r6) goto L11;
        if (r3 == null) goto L13;
        if (r3.equals(r6) == false) goto L13;
        return true;
    L11:
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        int r3 = this.zzb.hashCode();
        Character r4 = this.zzc;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 ^ r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder("BaseEncoding.");
        r3.append(this.zzb);
        if ((8 % this.zzb.zzb) == 0) goto L9;
        if (this.zzc != null) goto L7;
        r3.append(".omitPadding()");
        goto L9
    L7:
        r3.append(".withPadChar('");
        r3.append(this.zzc);
        r3.append("')");
    L9:
        return r3.toString();
    }

    @Override // com.google.android.gms.internal.fido.zzbf
    void zza(Appendable r3, byte[] r4, int r5, int r6) throws IOException {
        int r7 = 0;
        zzam.zze(0, r6, r4.length);
    L3:
        if (r7 >= r6) goto L5;
        zzc(r3, r4, r7, Math.min(this.zzb.zzd, r6 - r7));
        r7 = r7 + this.zzb.zzd;
        goto L3
    }

    @Override // com.google.android.gms.internal.fido.zzbf
    final int zzb(int r4) {
        zzbb r3 = this.zzb;
        return r3.zzc * zzbh.zza(r4, r3.zzd, RoundingMode.CEILING);
    }

    final void zzc(Appendable r8, byte[] r9, int r10, int r11) throws IOException {
        zzam.zze(r10, r10 + r11, r9.length);
        int r3 = 0;
        if (r11 > this.zzb.zzd) goto L5;
        boolean r4 = true;
    L6:
        zzam.zzc(r4);
        long r5 = 0;
        int r6 = 0;
    L8:
        if (r6 >= r11) goto L10;
        r5 = (r5 | ((long) (r9[r10 + r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) << 8;
        r6 = r6 + 1;
        goto L8
    L10:
        int r12 = ((r11 + 1) * 8) - this.zzb.zzb;
    L12:
        if (r3 >= (r11 * 8)) goto L15;
        zzbb r13 = this.zzb;
        r8.append(r13.zza(r13.zza & ((int) (r5 >>> (r12 - r3)))));
        r3 = r3 + this.zzb.zzb;
        goto L12
    L15:
        if (this.zzc != null) goto L17;
        return;
    L17:
        if (r3 >= (this.zzb.zzd * 8)) goto L23;
        this.zzc.getClass();
        r8.append('=');
        r3 = r3 + this.zzb.zzb;
        goto L17
    L23:
        return;
    L5:
        r4 = false;
        goto L6
    }

    zzbe(String r3, String r4, @CheckForNull Character r5) {
        this(new zzbb(r3, r4.toCharArray()), r5);
    }
}
