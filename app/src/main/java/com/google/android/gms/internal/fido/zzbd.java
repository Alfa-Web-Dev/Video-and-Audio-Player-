package com.google.android.gms.internal.fido;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzbd extends zzbe {
    zzbd(String r3, String r4, @CheckForNull Character r5) {
        zzbb r6 = new zzbb(r3, r4.toCharArray());
        super(r6, r5);
        if (zzbb.zzc(r6).length != 64) goto L5;
        boolean r7 = true;
    L6:
        zzam.zzc(r7);
        return;
    L5:
        r7 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.fido.zzbe, com.google.android.gms.internal.fido.zzbf
    final void zza(Appendable r6, byte[] r7, int r8, int r9) throws IOException {
        int r3 = 0;
        zzam.zze(0, r9, r7.length);
        int r10 = r9;
    L4:
        if (r10 < 3) goto L6;
        int r4 = r7[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r5 = r7[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r11 = ((r5 << 8) | (r4 << 16)) | (r7[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r6.append(this.zzb.zza(r11 >>> 18));
        r6.append(this.zzb.zza((r11 >>> 12) & 63));
        r6.append(this.zzb.zza((r11 >>> 6) & 63));
        r6.append(this.zzb.zza(r11 & 63));
        r3 = r3 + 3;
        r10 = r10 - 3;
        goto L4
    L6:
        if (r3 >= r9) goto L10;
        zzc(r6, r7, r3, r9 - r3);
        return;
    }
}
