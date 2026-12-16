package androidx.media3.common.util;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ void a(TelephonyManager r3, Executor r4, TelephonyCallback r5) {
        r3.registerTelephonyCallback(r4, r5);
    }
}
