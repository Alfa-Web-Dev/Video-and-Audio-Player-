package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface zzao {
    public static final zzao zzf = null;
    public static final zzao zzg = null;
    public static final zzao zzh = null;
    public static final zzao zzi = null;
    public static final zzao zzj = null;
    public static final zzao zzk = null;
    public static final zzao zzl = null;
    public static final zzao zzm = null;

    static {
        zzf = new zzat();
        zzg = new zzam();
        zzh = new zzag("continue");
        zzi = new zzag("break");
        zzj = new zzag("return");
        zzk = new zzaf(Boolean.TRUE);
        zzl = new zzaf(Boolean.FALSE);
        zzm = new zzas("");
    }

    String zzc();

    zzao zzcA(String r3, zzg r4, List r5);

    Double zzd();

    Boolean zze();

    Iterator zzf();

    zzao zzt();
}
