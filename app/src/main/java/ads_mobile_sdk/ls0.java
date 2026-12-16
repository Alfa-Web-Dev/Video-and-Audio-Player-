package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ls0 extends AbstractSafeParcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ls0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9724b;

    static {
        CREATOR = new ms0();
    }

    public ls0(String r3, int r4) {
        this.f9723a = r3;
        this.f9724b = r4;
    }

    public final int a() {
        return this.f9724b;
    }

    public final String b() {
        return this.f9723a;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ls0) == true) goto L8;
        return false;
    L8:
        ls0 r6 = (ls0) r5;
        if (Intrinsics.c(this.f9723a, r6.f9723a) == true) goto L12;
        return false;
    L12:
        if (this.f9724b == r6.f9724b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f9723a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        int r5 = Integer.hashCode(this.f9724b);
        return r5 + (r4 * 31);
    L5:
        r4 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "ExceptionParcel(message=" + this.f9723a + ", errorCode=" + this.f9724b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        Intrinsics.h(r4, "dest");
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, this.f9723a, false);
        SafeParcelWriter.writeInt(r4, 2, this.f9724b);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
