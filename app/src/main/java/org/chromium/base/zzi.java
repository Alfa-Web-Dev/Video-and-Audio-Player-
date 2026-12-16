package org.chromium.base;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
final class zzi implements Parcelable.Creator {
    zzi() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r6) {
        IAndroidInfo r3 = new IAndroidInfo();
        int r4 = r6.dataPosition();
        int r5 = r6.readInt();
        if (r5 < 4) goto L52;
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97595a = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97596b = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97597c = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97598d = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97599e = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97600f = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97601g = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97602h = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97603i = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        if (r6.readInt() == 0) goto L28;
        boolean r7 = true;
    L29:
        r3.f97604j = r7;     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97605k = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97606l = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97607m = r6.readInt();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97608n = r6.readInt();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97609o = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97610p = r6.readString();     // Catch: Throwable -> L45
        if ((r6.dataPosition() - r4) >= r5) goto L48;
        r3.f97611q = r6.readString();     // Catch: Throwable -> L45
        goto L48
    L28:
        r7 = false;
    L48:
        if (r4 > (Integer.MAX_VALUE - r5)) goto L56;
        r6.setDataPosition(r4 + r5);
        return r3;
    L56:
        throw new BadParcelableException("Overflow in the size of parcelable");
    L52:
        throw new BadParcelableException("Parcelable too small");     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        if (r4 > (Integer.MAX_VALUE - r5)) goto L56;
        r6.setDataPosition(r4 + r5);
        throw th;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new IAndroidInfo[r3];
    }
}
