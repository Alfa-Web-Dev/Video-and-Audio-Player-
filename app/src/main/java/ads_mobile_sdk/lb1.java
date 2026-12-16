package ads_mobile_sdk;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class lb1 extends ht implements mb1 {
    public static mb1 N(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.play.core.prewarm.protocol.IPrewarmService");
        if ((r4 instanceof mb1) == false) goto L10;
        return (mb1) r4;
    L10:
        return new kb1(r3);
    }
}
