package com.google.firebase.messaging;

import android.os.Bundle;
import androidx.collection.ArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class Constants {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f44213a = 0;

    public static final class AnalyticsKeys {
    }

    public static final class FirelogAnalytics {
    }

    public static final class MessageNotificationKeys {
    }

    public static final class MessagePayloadKeys {
        public static ArrayMap a(Bundle r5) {
            ArrayMap r3 = new ArrayMap();
            Iterator<String> r4 = r5.keySet().iterator();
        L4:
            if (r4.hasNext() == false) goto L18;
            String r6 = r4.next();
            Object r7 = r5.get(r6);
            if ((r7 instanceof String) == false) goto L4;
            String r8 = (String) r7;
            if (r6.startsWith("google.") == true) goto L4;
            if (r6.startsWith("gcm.") == true) goto L4;
            if (r6.equals(TypedValues.TransitionType.S_FROM) == true) goto L4;
            if (r6.equals("message_type") == true) goto L4;
            if (r6.equals("collapse_key") == true) goto L4;
            r3.put(r6, r8);
            goto L4
        L18:
            return r3;
        }
    }

    public static final class MessageTypes {
    }

    public static final class ScionAnalytics {

        public @interface MessageType {
        }
    }

    static {
        f44213a = TimeUnit.MINUTES.toMillis(3);
    }
}
