package com.google.android.gms.internal.measurement;

import androidx.exifinterface.media.ExifInterface;
import com.bytedance.adsdk.qam.a;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzah implements zzao {
    private final Double zza;

    public zzah(Double r3) {
        if (r3 != null) goto L6;
        this.zza = Double.valueOf(Double.NaN);
        return;
    L6:
        this.zza = r3;
    }

    public final boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzah) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzah) r3).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return zzc();
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        Double r3 = this.zza;
        if (Double.isNaN(r3.doubleValue()) == false) goto L7;
        return "NaN";
    L7:
        if (Double.isInfinite(r3.doubleValue()) == true) goto L9;
        BigDecimal r4 = a.a(BigDecimal.valueOf(r3.doubleValue()));
        DecimalFormat r5 = new DecimalFormat("0E0");
        r5.setRoundingMode(RoundingMode.HALF_UP);
        if (r4.scale() <= 0) goto L18;
        int r6 = r4.precision();
    L19:
        r5.setMinimumFractionDigits(r6 - 1);
        String r7 = r5.format(r4);
        int r8 = r7.indexOf(ExifInterface.LONGITUDE_EAST);
        if (r8 <= 0) goto L32;
        int r9 = Integer.parseInt(r7.substring(r8 + 1));
        if (r9 < 0) goto L24;
    L25:
        if (r9 < 0) goto L31;
        if (r9 >= 21) goto L31;
    L29:
        return r4.toPlainString();
    L31:
        return r7.replace("E-", "e-").replace(ExifInterface.LONGITUDE_EAST, "e+");
    L24:
        if (r9 > (-7)) goto L29;
    L32:
        return r7;
    L18:
        r6 = r4.scale();
        goto L19
    L9:
        if (r3.doubleValue() <= 0.0d) goto L12;
        return "Infinity";
    L12:
        return "-Infinity";
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzcA(String r3, zzg r4, List r5) {
        if (InAppPurchaseConstants.METHOD_TO_STRING.equals(r3) == false) goto L7;
        return new zzas(zzc());
    L7:
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", new Object[]{zzc(), r3}));
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Double zzd() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Boolean zze() {
        Double r3 = this.zza;
        boolean r4 = false;
        if (Double.isNaN(r3.doubleValue()) == true) goto L8;
        if (r3.doubleValue() == 0.0d) goto L8;
        r4 = true;
    L8:
        return Boolean.valueOf(r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Iterator zzf() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzt() {
        return new zzah(this.zza);
    }
}
