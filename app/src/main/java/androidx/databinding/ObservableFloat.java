package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableFloat extends BaseObservableField implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableFloat> CREATOR = null;
    static final long serialVersionUID = 1;
    private float mValue;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ObservableFloat(float r3) {
        this.mValue = r3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float get() {
        return this.mValue;
    }

    public void set(float r3) {
        if (r3 == this.mValue) goto L6;
        this.mValue = r3;
        notifyChange();
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeFloat(this.mValue);
    }

    public ObservableFloat() {
    }

    public ObservableFloat(Observable... r3) {
        super(r3);
    }
}
