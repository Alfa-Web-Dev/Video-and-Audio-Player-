package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes.dex */
public final class uz2 extends AbstractSafeParcelable {
    public static final Parcelable.Creator<uz2> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16393e;

    static {
        CREATOR = new vz2();
    }

    public uz2(int r3, int r4, int r5, String r6, String r7) {
        this.f16389a = r3;
        this.f16390b = r4;
        this.f16391c = r6;
        this.f16392d = r7;
        this.f16393e = r5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, this.f16389a);
        SafeParcelWriter.writeInt(r4, 2, this.f16390b);
        SafeParcelWriter.writeString(r4, 3, this.f16391c, false);
        SafeParcelWriter.writeString(r4, 4, this.f16392d, false);
        SafeParcelWriter.writeInt(r4, 5, this.f16393e);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
