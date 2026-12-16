package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = null;
    private final VersionedParcelable mParcel;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ParcelImpl(VersionedParcelable r3) {
        this.mParcel = r3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public <T extends VersionedParcelable> T getVersionedParcel() {
        return (T) this.mParcel;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        new VersionedParcelParcel(r3).writeVersionedParcelable(this.mParcel);
    }

    protected ParcelImpl(Parcel r3) {
        this.mParcel = new VersionedParcelParcel(r3).readVersionedParcelable();
    }
}
