package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableLong extends BaseObservableField implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableLong> CREATOR = null;
    static final long serialVersionUID = 1;
    private long mValue;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ObservableLong(long r3) {
        this.mValue = r3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long get() {
        return this.mValue;
    }

    public void set(long r3) {
        if (r3 == this.mValue) goto L6;
        this.mValue = r3;
        notifyChange();
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.mValue);
    }

    public ObservableLong() {
    }

    public ObservableLong(Observable... r3) {
        super(r3);
    }
}
