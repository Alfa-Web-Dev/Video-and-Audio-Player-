package androidx.test.internal.util;

import android.util.Log;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class LogUtil {
    private static volatile String myProcName;

    public interface Supplier {
        String get();
    }

    static {
    }

    public LogUtil() {
    }

    public static /* synthetic */ String a(String r3) {
        return r3;
    }

    public static /* synthetic */ String b(String r3) {
        return r3 + " in " + procName();
    }

    private static boolean isLoggable(String r3, int r4) {
        if (r3.length() <= 23) goto L6;
        r3 = r3.substring(0, 22);
    L6:
        return Log.isLoggable(r3, r4);
    }

    public static Supplier lazyArg(Supplier r3) {
        return r3;
    }

    public static void logDebug(String r3, final String r4, Object... r5) {
        logDebug(r3, new c(r4), r5);
    }

    public static void logDebugWithProcess(String r3, final String r4, Object... r5) {
        logDebug(r3, new b(r4), r5);
    }

    private static final String procName() {
        String r3 = myProcName;
        if (r3 != null) goto L15;
        String r4 = ProcSummary.summarize("self").cmdline;     // Catch: ProcSummary.SummaryException -> L6
    L8:
        if (r4.length() > 64) goto L10;
        return r4;
    L10:
        if (r4.contains("-classpath") == false) goto L17;
        return "robolectric";
    L17:
        return r4;
    L6:
        r4 = "unknown";
        goto L8
    L15:
        return r3;
    }

    private static void logDebug(String r4, Supplier r5, Object... r6) {
        if (isLoggable(r4, 3) == false) goto L17;
        Object[] r3 = new Object[r6.length];
        int r7 = 0;
    L6:
        if (r7 >= r6.length) goto L12;
        Object r8 = r6[r7];
        if ((r8 instanceof Supplier) == false) goto L10;
        r3[r7] = ((Supplier) r8).get();
    L11:
        r7 = r7 + 1;
        goto L6
    L10:
        r3[r7] = r8;
        goto L11
    L12:
        Log.d(r4, String.format(r5.get(), r3));
        return;
    }
}
