package ads_mobile_sdk;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class zo {
    public zo() {
    }

    public static eu0 a(Context r3, String r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r3 != null) goto L16;
        return null;
    L16:
    L11:
        e = move-exception;
        Log.e("OMIDLIB", "Error creating attestation mechanism: ".concat(r4), e);
        return null;
    L8:
        if ("FireTVFOSDAT".equals(r4) == false) goto L13;
        return new eu0(r3);
    L13:
        return null;
    }
}
