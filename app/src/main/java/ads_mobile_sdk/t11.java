package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes.dex */
public final class t11 extends AbstractSafeParcelable {
    public static final Parcelable.Creator<t11> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14999c;

    static {
        CREATOR = new u11();
    }

    public t11(int r3, String r4, String r5) {
        this.f14997a = r3;
        this.f14998b = r4;
        this.f14999c = r5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, this.f14997a);
        SafeParcelWriter.writeString(r4, 2, this.f14998b, false);
        SafeParcelWriter.writeString(r4, 3, this.f14999c, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
