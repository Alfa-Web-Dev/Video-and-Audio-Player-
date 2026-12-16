package androidx.test.core.os;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class Parcelables {
    private Parcelables() {
    }

    public static <T extends Parcelable> T forceParcel(T r3, Parcelable.Creator<T> r4) {
        Parcel r5 = Parcel.obtain();
        r3.writeToParcel(r5, 0);     // Catch: Throwable -> L6
        r5.setDataPosition(0);     // Catch: Throwable -> L6
        T r6 = r4.createFromParcel(r5);     // Catch: Throwable -> L6
        r5.recycle();
        return r6;
    L6:
        th = move-exception;
        r5.recycle();
        throw th;
    }
}
