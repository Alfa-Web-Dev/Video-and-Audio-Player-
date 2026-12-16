package org.chromium.base;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
final class zzk implements Parcelable.Creator {
    zzk() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r8) {
        IDeviceInfo r3 = new IDeviceInfo();
        int r4 = r8.dataPosition();
        int r5 = r8.readInt();
        if (r5 < 4) goto L53;
        if ((r8.dataPosition() - r4) >= r5) goto L49;
        r3.f97623a = r8.readString();     // Catch: Throwable -> L46
        if ((r8.dataPosition() - r4) >= r5) goto L49;
        boolean r6 = false;
        if (r8.readInt() == 0) goto L12;
        boolean r7 = true;
    L13:
        r3.f97624b = r7;     // Catch: Throwable -> L46
        if ((r8.dataPosition() - r4) >= r5) goto L49;
        if (r8.readInt() == 0) goto L18;
        boolean r9 = true;
    L19:
        r3.f97625c = r9;     // Catch: Throwable -> L46
        if ((r8.dataPosition() - r4) >= r5) goto L49;
        if (r8.readInt() == 0) goto L24;
        boolean r10 = true;
    L25:
        r3.f97626d = r10;     // Catch: Throwable -> L46
        if ((r8.dataPosition() - r4) >= r5) goto L49;
        if (r8.readInt() == 0) goto L30;
        boolean r11 = true;
    L31:
        r3.f97627e = r11;     // Catch: Throwable -> L46
        if ((r8.dataPosition() - r4) >= r5) goto L49;
        r3.f97628f = r8.readInt();     // Catch: Throwable -> L46
        if ((r8.dataPosition() - r4) >= r5) goto L49;
        if (r8.readInt() == 0) goto L38;
        boolean r12 = true;
    L39:
        r3.f97629g = r12;     // Catch: Throwable -> L46
        if ((r8.dataPosition() - r4) >= r5) goto L49;
        if (r8.readInt() == 0) goto L44;
        r6 = true;
    L44:
        r3.f97630h = r6;     // Catch: Throwable -> L46
        goto L49
    L38:
        r12 = false;
        goto L39
    L30:
        r11 = false;
        goto L31
    L24:
        r10 = false;
        goto L25
    L18:
        r9 = false;
        goto L19
    L12:
        r7 = false;
    L49:
        if (r4 > (Integer.MAX_VALUE - r5)) goto L57;
        r8.setDataPosition(r4 + r5);
        return r3;
    L57:
        throw new BadParcelableException("Overflow in the size of parcelable");
    L53:
        throw new BadParcelableException("Parcelable too small");     // Catch: Throwable -> L46
    L46:
        th = move-exception;
        if (r4 > (Integer.MAX_VALUE - r5)) goto L57;
        r8.setDataPosition(r4 + r5);
        throw th;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new IDeviceInfo[r3];
    }
}
