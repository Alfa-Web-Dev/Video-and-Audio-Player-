package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class fn0 extends AbstractSafeParcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<fn0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4871a;

    static {
        CREATOR = new gn0();
    }

    public fn0(String r3) {
        Intrinsics.h(r3, "packageName");
        this.f4871a = r3;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof fn0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f4871a, ((fn0) r4).f4871a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f4871a.hashCode();
    }

    public final String toString() {
        return "DecagonRequestParcel(packageName=" + this.f4871a + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        Intrinsics.h(r4, "dest");
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, this.f4871a, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
