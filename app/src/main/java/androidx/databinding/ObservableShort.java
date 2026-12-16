package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableShort extends BaseObservableField implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableShort> CREATOR = null;
    static final long serialVersionUID = 1;
    private short mValue;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ObservableShort(short r3) {
        this.mValue = r3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public short get() {
        return this.mValue;
    }

    public void set(short r3) {
        if (r3 == this.mValue) goto L6;
        this.mValue = r3;
        notifyChange();
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.mValue);
    }

    public ObservableShort() {
    }

    public ObservableShort(Observable... r3) {
        super(r3);
    }
}
