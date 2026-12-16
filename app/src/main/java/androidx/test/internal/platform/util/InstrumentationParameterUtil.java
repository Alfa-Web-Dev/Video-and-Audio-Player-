package androidx.test.internal.platform.util;

import androidx.test.internal.util.Checks;
import androidx.test.platform.app.InstrumentationRegistry;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class InstrumentationParameterUtil {
    public InstrumentationParameterUtil() {
    }

    public static long getTimeoutMillis(String r4, long r5) {
        if (r5 == 0) goto L5;
        boolean r3 = true;
    L6:
        Checks.checkArgument(r3, "default timeout value cannot be zero");
        long r6 = Long.parseLong(InstrumentationRegistry.getArguments().getString(r4, "0"));
        if (r6 == 0) goto L11;
        r5 = r6;
    L11:
        if (r5 < 0) goto L13;
        return r5;
    L13:
        return TimeUnit.DAYS.toMillis(1);
    L5:
        r3 = false;
        goto L6
    }
}
