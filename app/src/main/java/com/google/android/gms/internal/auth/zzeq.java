package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzeq {
    private static final zzeq zzb = null;
    final zzgv zza;
    private boolean zzc;
    private boolean zzd;

    static {
        zzb = new zzeq(true);
    }

    private zzeq() {
        this.zza = new zzgl(16);
    }

    public static zzeq zza() {
        throw null;
    }

    private static final void zzd(zzep r3, Object r4) {
        zzho r5 = r3.zzb();
        byte[] r6 = zzfa.zzd;
        r4.getClass();
        zzho r7 = zzho.zza;
        zzhp r8 = zzhp.zza;
        switch(r5.zza().ordinal()) {
            case 0: goto L25;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L16;
            case 7: goto L11;
            case 8: goto L6;
            default: goto L29;
        };
    L20:
        boolean r9 = r4 instanceof String;
    L26:
        if (r9 == false) goto L29;
        return;
    L21:
        r9 = r4 instanceof Boolean;
        goto L26
    L22:
        r9 = r4 instanceof Double;
        goto L26
    L23:
        r9 = r4 instanceof Float;
        goto L26
    L24:
        r9 = r4 instanceof Long;
        goto L26
    L25:
        r9 = r4 instanceof Integer;
        goto L26
    L6:
        if ((r4 instanceof zzfx) == false) goto L8;
        return;
    L8:
        if ((r4 instanceof zzfc) == false) goto L29;
        return;
    L11:
        if ((r4 instanceof Integer) == false) goto L13;
        return;
    L13:
        if ((r4 instanceof zzex) == false) goto L29;
        return;
    L16:
        if ((r4 instanceof zzef) == false) goto L18;
        return;
    L18:
        if ((r4 instanceof byte[]) == false) goto L29;
        return;
    L29:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r3.zza()), r3.zzb().zza(), r4.getClass().getName()}));
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzeq r3 = new zzeq();
        int r4 = 0;
    L4:
        if (r4 >= this.zza.zzb()) goto L6;
        Map.Entry r5 = this.zza.zzg(r4);
        r3.zzc((zzep) r5.getKey(), r5.getValue());
        r4 = r4 + 1;
        goto L4
    L6:
        Iterator r6 = this.zza.zzc().iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        Map.Entry r7 = (Map.Entry) r6.next();
        r3.zzc((zzep) r7.getKey(), r7.getValue());
        goto L8
    L10:
        r3.zzd = this.zzd;
        return r3;
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzeq) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzeq) r3).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzc == true) goto L16;
        int r3 = 0;
    L6:
        if (r3 >= this.zza.zzb()) goto L11;
        Map.Entry r4 = this.zza.zzg(r3);
        if ((r4.getValue() instanceof zzev) == false) goto L10;
        ((zzev) r4.getValue()).zzi();
    L10:
        r3 = r3 + 1;
        goto L6
    L11:
        this.zza.zza();
        this.zzc = true;
        return;
    }

    public final void zzc(zzep r4, Object r5) {
        if (r4.zzc() == true) goto L5;
        zzd(r4, r5);
    L14:
        if ((r5 instanceof zzfc) == false) goto L16;
        this.zzd = true;
    L16:
        this.zza.zze(r4, r5);
        return;
    L5:
        if ((r5 instanceof List) == false) goto L11;
        ArrayList r3 = new ArrayList();
        r3.addAll((List) r5);
        int r6 = r3.size();
        int r7 = 0;
    L7:
        if (r7 >= r6) goto L9;
        zzd(r4, r3.get(r7));
        r7 = r7 + 1;
        goto L7
    L9:
        r5 = r3;
        goto L14
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private zzeq(boolean r3) {
        this.zza = new zzgl(0);
        zzb();
        zzb();
    }
}
