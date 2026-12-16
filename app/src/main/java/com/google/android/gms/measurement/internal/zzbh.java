package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbh implements Parcelable.Creator {
    public zzbh() {
    }

    static void zza(zzbg r4, Parcel r5, int r6) {
        String r3 = r4.zza;
        int r7 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, r3, false);
        SafeParcelWriter.writeParcelable(r5, 3, r4.zzb, r6, false);
        SafeParcelWriter.writeString(r5, 4, r4.zzc, false);
        SafeParcelWriter.writeLong(r5, 5, r4.zzd);
        SafeParcelWriter.finishObjectHeader(r5, r7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r11) {
        int r3 = SafeParcelReader.validateObjectHeader(r11);
        long r8 = 0;
        String r5 = null;
        zzbe r6 = null;
        String r7 = null;
    L4:
        if (r11.dataPosition() >= r3) goto L18;
        int r4 = SafeParcelReader.readHeader(r11);
        int r9 = SafeParcelReader.getFieldId(r4);
        if (r9 != 2) goto L8;
        r5 = SafeParcelReader.createString(r11, r4);
        goto L4
    L8:
        if (r9 != 3) goto L10;
        r6 = (zzbe) SafeParcelReader.createParcelable(r11, r4, zzbe.CREATOR);
        goto L4
    L10:
        if (r9 != 4) goto L12;
        r7 = SafeParcelReader.createString(r11, r4);
        goto L4
    L12:
        if (r9 != 5) goto L13;
        r8 = SafeParcelReader.readLong(r11, r4);
        goto L4
    L13:
        SafeParcelReader.skipUnknownField(r11, r4);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r11, r3);
        return new zzbg(r5, r6, r7, r8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzbg[r3];
    }
}
