package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableParcelable<T extends Parcelable> extends ObservableField<T> implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableParcelable> CREATOR = null;
    static final long serialVersionUID = 1;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ObservableParcelable(T r3) {
        super(r3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeParcelable(get(), 0);
    }

    public ObservableParcelable() {
    }
}
