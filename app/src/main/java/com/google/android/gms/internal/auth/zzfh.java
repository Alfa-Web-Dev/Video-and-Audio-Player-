package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzfh extends zzfl {
    private static final Class zza = null;

    static {
        zza = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();
    }

    /* synthetic */ zzfh(zzfg r3) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.zzfl
    final void zza(Object r4, long r5) {
        List r3 = (List) zzhj.zzf(r4, r5);
        if ((r3 instanceof zzff) == false) goto L6;
        Object r6 = ((zzff) r3).zze();
    L17:
        zzhj.zzp(r4, r5, r6);
        return;
    L6:
        if (zza.isAssignableFrom(r3.getClass()) == false) goto L9;
        return;
    L9:
        if ((r3 instanceof zzge) == true) goto L11;
    L16:
        r6 = Collections.unmodifiableList(r3);
        goto L17
    L11:
        if ((r3 instanceof zzez) == false) goto L16;
        zzez r7 = (zzez) r3;
        if (r7.zzc() == false) goto L19;
        r7.zzb();
        return;
    }

    @Override // com.google.android.gms.internal.auth.zzfl
    final void zzb(Object r5, Object r6, long r7) {
        List r8 = (List) zzhj.zzf(r6, r7);
        int r3 = r8.size();
        List r4 = (List) zzhj.zzf(r5, r7);
        if (r4.isEmpty() == false) goto L15;
        if ((r4 instanceof zzff) == false) goto L8;
        List r9 = new zzfe(r3);
    L13:
        zzhj.zzp(r5, r7, r9);
        List r10 = r9;
    L28:
        int r11 = r10.size();
        int r12 = r8.size();
        if (r11 <= 0) goto L32;
        if (r12 <= 0) goto L32;
        r10.addAll(r8);
    L32:
        if (r11 <= 0) goto L35;
        r8 = r10;
    L35:
        zzhj.zzp(r5, r7, r8);
        return;
    L8:
        if ((r4 instanceof zzge) == true) goto L10;
    L12:
        r9 = new ArrayList(r3);
        goto L13
    L10:
        if ((r4 instanceof zzez) == false) goto L12;
        r9 = ((zzez) r4).zzd(r3);
        goto L13
    L15:
        if (zza.isAssignableFrom(r4.getClass()) == false) goto L19;
        ArrayList r13 = new ArrayList(r4.size() + r3);
        r13.addAll(r4);
        zzhj.zzp(r5, r7, r13);
        List r14 = r13;
    L17:
        r10 = r14;
        goto L28
    L19:
        if ((r4 instanceof zzhe) == false) goto L21;
        zzfe r15 = new zzfe(r4.size() + r3);
        int r16 = r15.size();
        r15.addAll(r16, (zzhe) r4);
        zzhj.zzp(r5, r7, r15);
        r14 = r15;
        goto L17
    L21:
        boolean r17 = r4 instanceof zzge;
        r10 = r4;
        if (r17 == false) goto L28;
        boolean r18 = r4 instanceof zzez;
        r10 = r4;
        if (r18 == false) goto L28;
        zzez r19 = (zzez) r4;
        r10 = r4;
        if (r19.zzc() == true) goto L28;
        zzez r20 = r19.zzd(r4.size() + r3);
        zzhj.zzp(r5, r7, r20);
        r10 = r20;
        goto L28
    }

    private zzfh() {
        super(null);
    }
}
