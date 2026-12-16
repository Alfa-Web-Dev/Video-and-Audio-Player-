package androidx.core.telephony;

import android.os.Build;
import android.telephony.SubscriptionManager;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(22)
public class SubscriptionManagerCompat {
    private static Method sGetSlotIndexMethod;

    @RequiresApi(29)
    private static class Api29Impl {
        private Api29Impl() {
        }

        static int getSlotIndex(int r3) {
            return SubscriptionManager.getSlotIndex(r3);
        }
    }

    private SubscriptionManagerCompat() {
    }

    public static int getSlotIndex(int r5) {
        if (r5 != (-1)) goto L5;
        return -1;
    L5:
        int r3 = Build.VERSION.SDK_INT;
        if (r3 >= 29) goto L8;
        if (sGetSlotIndexMethod != null) goto L16;
        Class r4 = Integer.TYPE;
        if (r3 < 26) goto L14;
        sGetSlotIndexMethod = SubscriptionManager.class.getDeclaredMethod("getSlotIndex", new Class[]{r4});     // Catch: Throwable -> L21 Throwable -> L21 Throwable -> L21
    L15:
        sGetSlotIndexMethod.setAccessible(true);     // Catch: Throwable -> L21 Throwable -> L21 Throwable -> L21
        goto L16
    L14:
        sGetSlotIndexMethod = SubscriptionManager.class.getDeclaredMethod("getSlotId", new Class[]{r4});     // Catch: Throwable -> L21 Throwable -> L21 Throwable -> L21
    L16:
        Integer r6 = (Integer) sGetSlotIndexMethod.invoke(null, new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L21 Throwable -> L21 Throwable -> L21
        if (r6 == null) goto L20;
        return r6.intValue();
    L20:
        return -1;
    L8:
        return Api29Impl.getSlotIndex(r5);
    }
}
