package androidx.test.internal.util;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ParcelableIBinder implements Parcelable {
    public static final Parcelable.Creator<ParcelableIBinder> CREATOR = null;
    private final IBinder iBinder;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ParcelableIBinder(IBinder r3) {
        this.iBinder = (IBinder) Checks.checkNotNull(r3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IBinder getIBinder() {
        return this.iBinder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeStrongBinder(this.iBinder);
    }

    protected ParcelableIBinder(Parcel r3) {
        this.iBinder = r3.readStrongBinder();
    }
}
