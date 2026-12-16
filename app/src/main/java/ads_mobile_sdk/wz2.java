package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class wz2 extends AbstractSafeParcelable {
    public static final Parcelable.Creator<wz2> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f17978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17979c;

    static {
        CREATOR = new xz2();
    }

    public wz2(byte[] r3, int r4, int r5) {
        this.f17977a = r4;
        if (r3 != null) goto L5;
        byte[] r6 = null;
    L6:
        this.f17978b = r6;
        this.f17979c = r5;
        return;
    L5:
        r6 = Arrays.copyOf(r3, r3.length);
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, this.f17977a);
        SafeParcelWriter.writeByteArray(r4, 2, this.f17978b, false);
        SafeParcelWriter.writeInt(r4, 3, this.f17979c);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
