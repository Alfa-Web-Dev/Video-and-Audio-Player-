package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes.dex */
public final class v11 extends AbstractSafeParcelable {
    public static final Parcelable.Creator<v11> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ci f16419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f16420c;

    static {
        CREATOR = new w11();
    }

    public v11(byte[] r3, int r4) {
        this.f16418a = r4;
        this.f16419b = null;
        this.f16420c = r3;
        a();
    }

    public final void a() {
        ci r3 = this.f16419b;
        if (r3 == null) goto L5;
    L7:
        if (r3 != null) goto L9;
    L11:
        if (r3 != null) goto L13;
    L17:
        if (r3 != null) goto L23;
        if (this.f16420c != null) goto L23;
        throw new IllegalStateException("Invalid internal representation - empty");
    L23:
        throw new IllegalStateException("Impossible");
    L13:
        if (this.f16420c == null) goto L17;
        throw new IllegalStateException("Invalid internal representation - full");
    L9:
        if (this.f16420c != null) goto L11;
        return;
    L5:
        if (this.f16420c == null) goto L7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, this.f16418a);
        byte[] r3 = this.f16420c;
        if (r3 != null) goto L6;
        r3 = this.f16419b.c();
    L6:
        SafeParcelWriter.writeByteArray(r4, 2, r3, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
