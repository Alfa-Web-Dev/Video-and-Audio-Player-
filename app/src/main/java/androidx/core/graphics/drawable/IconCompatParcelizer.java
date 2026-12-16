package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class IconCompatParcelizer {
    public IconCompatParcelizer() {
    }

    public static IconCompat read(VersionedParcel r3) {
        IconCompat r4 = new IconCompat();
        r4.mType = r3.readInt(r4.mType, 1);
        r4.mData = r3.readByteArray(r4.mData, 2);
        r4.mParcelable = r3.readParcelable(r4.mParcelable, 3);
        r4.mInt1 = r3.readInt(r4.mInt1, 4);
        r4.mInt2 = r3.readInt(r4.mInt2, 5);
        r4.mTintList = (ColorStateList) r3.readParcelable(r4.mTintList, 6);
        r4.mTintModeStr = r3.readString(r4.mTintModeStr, 7);
        r4.mString1 = r3.readString(r4.mString1, 8);
        r4.onPostParceling();
        return r4;
    }

    public static void write(IconCompat r3, VersionedParcel r4) {
        r4.setSerializationFlags(true, true);
        r3.onPreParceling(r4.isStream());
        int r5 = r3.mType;
        if ((-1) == r5) goto L5;
        r4.writeInt(r5, 1);
    L5:
        byte[] r6 = r3.mData;
        if (r6 == null) goto L8;
        r4.writeByteArray(r6, 2);
    L8:
        Parcelable r7 = r3.mParcelable;
        if (r7 == null) goto L11;
        r4.writeParcelable(r7, 3);
    L11:
        int r8 = r3.mInt1;
        if (r8 == 0) goto L14;
        r4.writeInt(r8, 4);
    L14:
        int r9 = r3.mInt2;
        if (r9 == 0) goto L17;
        r4.writeInt(r9, 5);
    L17:
        ColorStateList r10 = r3.mTintList;
        if (r10 == null) goto L20;
        r4.writeParcelable(r10, 6);
    L20:
        String r11 = r3.mTintModeStr;
        if (r11 == null) goto L23;
        r4.writeString(r11, 7);
    L23:
        String r12 = r3.mString1;
        if (r12 == null) goto L27;
        r4.writeString(r12, 8);
        return;
    }
}
