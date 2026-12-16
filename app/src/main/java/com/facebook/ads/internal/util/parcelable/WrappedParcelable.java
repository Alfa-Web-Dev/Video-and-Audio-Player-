package com.facebook.ads.internal.util.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public class WrappedParcelable implements Parcelable {
    public static final Parcelable.Creator<WrappedParcelable> CREATOR = null;

    @Nullable
    private final byte[] mParcelableBytes;

    static {
        CREATOR = new AnonymousClass1();
    }

    protected WrappedParcelable(Parcel r3) {
        this.mParcelableBytes = r3.createByteArray();
    }

    public static byte[] marshallParcelable(Parcelable r3) {
        Parcel r4 = Parcel.obtain();
        r4.writeParcelable(r3, 0);
        byte[] r5 = r4.marshall();
        r4.recycle();
        return r5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public Parcelable unwrap(ClassLoader r5) {
        Parcel r3 = Parcel.obtain();
        byte[] r4 = this.mParcelableBytes;
        if (r4 == null) goto L6;
        r3.unmarshall(r4, 0, r4.length);
        r3.setDataPosition(0);
        Parcelable r6 = r3.readParcelable(r5);
        r3.recycle();
        return r6;
    L6:
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeByteArray(this.mParcelableBytes);
    }

    public WrappedParcelable(Parcelable r3) {
        this.mParcelableBytes = marshallParcelable(r3);
    }

    public WrappedParcelable(@Nullable byte[] r3) {
        this.mParcelableBytes = r3;
    }
}
