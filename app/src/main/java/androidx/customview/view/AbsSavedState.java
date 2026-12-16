package androidx.customview.view;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public abstract class AbsSavedState implements Parcelable {
    public static final Parcelable.Creator<AbsSavedState> CREATOR = null;
    public static final AbsSavedState EMPTY_STATE = null;
    private final Parcelable mSuperState;

    static {
        EMPTY_STATE = new AnonymousClass1();
        CREATOR = new AnonymousClass2();
    }

    /* synthetic */ AbsSavedState(AnonymousClass1 r3) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Parcelable getSuperState() {
        return this.mSuperState;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeParcelable(this.mSuperState, r4);
    }

    private AbsSavedState() {
        this.mSuperState = null;
    }

    protected AbsSavedState(@NonNull Parcelable r3) {
        if (r3 == null) goto L11;
        if (r3 != EMPTY_STATE) goto L8;
        r3 = null;
    L8:
        this.mSuperState = r3;
        return;
    L11:
        throw new IllegalArgumentException("superState must not be null");
    }

    protected AbsSavedState(@NonNull Parcel r3) {
        this(r3, null);
    }

    protected AbsSavedState(@NonNull Parcel r3, @Nullable ClassLoader r4) {
        Parcelable r5 = r3.readParcelable(r4);
        if (r5 != null) goto L6;
        r5 = EMPTY_STATE;
    L6:
        this.mSuperState = r5;
    }
}
