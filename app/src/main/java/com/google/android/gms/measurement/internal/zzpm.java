package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpm implements Parcelable.Creator {
    public zzpm() {
    }

    static void zza(zzpl r5, Parcel r6, int r7) {
        int r8 = r5.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeInt(r6, 1, r8);
        SafeParcelWriter.writeString(r6, 2, r5.zzb, false);
        SafeParcelWriter.writeLong(r6, 3, r5.zzc);
        SafeParcelWriter.writeLongObject(r6, 4, r5.zzd, false);
        SafeParcelWriter.writeFloatObject(r6, 5, null, false);
        SafeParcelWriter.writeString(r6, 6, r5.zze, false);
        SafeParcelWriter.writeString(r6, 7, r5.zzf, false);
        SafeParcelWriter.writeDoubleObject(r6, 8, r5.zzg, false);
        SafeParcelWriter.finishObjectHeader(r6, r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r17) {
        int r3 = SafeParcelReader.validateObjectHeader(r17);
        String r8 = null;
        Long r11 = null;
        Float r12 = null;
        String r13 = null;
        String r14 = null;
        Double r15 = null;
        long r9 = 0;
        int r7 = 0;
    L4:
        if (r17.dataPosition() >= r3) goto L16;
        int r4 = SafeParcelReader.readHeader(r17);
        switch(SafeParcelReader.getFieldId(r4)) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        r15 = SafeParcelReader.readDoubleObject(r17, r4);
        goto L4
    L9:
        r14 = SafeParcelReader.createString(r17, r4);
        goto L4
    L10:
        r13 = SafeParcelReader.createString(r17, r4);
        goto L4
    L11:
        r12 = SafeParcelReader.readFloatObject(r17, r4);
        goto L4
    L12:
        r11 = SafeParcelReader.readLongObject(r17, r4);
        goto L4
    L13:
        r9 = SafeParcelReader.readLong(r17, r4);
        goto L4
    L14:
        r8 = SafeParcelReader.createString(r17, r4);
        goto L4
    L15:
        r7 = SafeParcelReader.readInt(r17, r4);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r17, r4);
        goto L4
    L16:
        SafeParcelReader.ensureAtEnd(r17, r3);
        return new zzpl(r7, r8, r9, r11, r12, r13, r14, r15);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new zzpl[r3];
    }
}
