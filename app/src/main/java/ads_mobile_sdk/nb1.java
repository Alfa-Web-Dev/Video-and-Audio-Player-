package ads_mobile_sdk;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class nb1 extends ht {
    public nb1() {
        super("com.google.android.play.core.prewarm.protocol.IPrewarmServiceCallback");
    }

    @Override // ads_mobile_sdk.ht
    public final boolean a(int r3, Parcel r4, Parcel r5) {
        if (r3 != 1) goto L17;
        Parcelable.Creator r6 = Bundle.CREATOR;
        int r7 = b00.f818a;
        if (r4.readInt() != 0) goto L7;
        Parcelable r8 = null;
    L8:
        Bundle r9 = (Bundle) r8;
        int r10 = r4.dataAvail();
        if (r10 > 0) goto L16;
        sy2 r11 = ((ry2) this).f14086a;
        if (r11.f14952a == null) goto L14;
        sy2.f14950c.a("detach", new Object[0]);
        pk3 r12 = r11.f14952a;
        r12.getClass();
        r12.b(new kk3(r12));
    L14:
        return true;
    L16:
        throw new BadParcelableException(pk.a("Parcel data not fully consumed, unread size: ", r10));
    L7:
        r8 = (Parcelable) r6.createFromParcel(r4);
        goto L8
    L17:
        return false;
    }
}
