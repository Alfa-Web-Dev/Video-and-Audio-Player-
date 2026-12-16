package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableChar extends BaseObservableField implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableChar> CREATOR = null;
    static final long serialVersionUID = 1;
    private char mValue;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ObservableChar(char r3) {
        this.mValue = r3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public char get() {
        return this.mValue;
    }

    public void set(char r3) {
        if (r3 == this.mValue) goto L6;
        this.mValue = r3;
        notifyChange();
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.mValue);
    }

    public ObservableChar() {
    }

    public ObservableChar(Observable... r3) {
        super(r3);
    }
}
