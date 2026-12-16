package org.chromium.base;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
final class zzj implements Parcelable.Creator {
    zzj() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        IApkInfo r3 = new IApkInfo();
        int r4 = r8.dataPosition();
        int r5 = r8.readInt();
        if (r5 < 4) goto L43;
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        r3.f97612a = r8.readString();     // Catch: Throwable -> L36
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        r3.f97613b = r8.readString();     // Catch: Throwable -> L36
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        r3.f97614c = r8.readString();     // Catch: Throwable -> L36
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        r3.f97615d = r8.readString();     // Catch: Throwable -> L36
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        boolean r6 = false;
        if (r8.readInt() == 0) goto L18;
        boolean r7 = true;
    L19:
        r3.f97616e = r7;     // Catch: Throwable -> L36
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        if (r8.readInt() == 0) goto L24;
        r6 = true;
    L24:
        r3.f97617f = r6;     // Catch: Throwable -> L36
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        r3.f97618g = r8.readString();     // Catch: Throwable -> L36
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        r3.f97619h = r8.readString();     // Catch: Throwable -> L36
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        r3.f97620i = r8.readString();     // Catch: Throwable -> L36
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        r3.f97621j = r8.readString();     // Catch: Throwable -> L36
        if ((r8.dataPosition() - r4) >= r5) goto L39;
        r3.f97622k = r8.readInt();     // Catch: Throwable -> L36
        goto L39
    L18:
        r7 = false;
    L39:
        if (r4 > (Integer.MAX_VALUE - r5)) goto L47;
        r8.setDataPosition(r4 + r5);
        return r3;
    L47:
        throw new BadParcelableException("Overflow in the size of parcelable");
    L43:
        throw new BadParcelableException("Parcelable too small");     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        if (r4 > (Integer.MAX_VALUE - r5)) goto L47;
        r8.setDataPosition(r4 + r5);
        throw th;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new IApkInfo[r3];
    }
}
