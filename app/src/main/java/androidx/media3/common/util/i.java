package androidx.media3.common.util;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class i {
    public static /* bridge */ /* synthetic */ void a(TelephonyManager r3, TelephonyCallback r4) {
        r3.unregisterTelephonyCallback(r4);
    }
}
