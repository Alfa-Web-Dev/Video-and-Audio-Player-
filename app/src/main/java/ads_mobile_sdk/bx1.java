package ads_mobile_sdk;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class bx1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1580a;

    public bx1(String r3) {
        this.f1580a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ") + r3;
    }

    public static String a(String r3, String r4, Object... r5) {
        if (r5.length <= 0) goto L9;
        r4 = String.format(Locale.US, r4, r5);     // Catch: IllegalFormatException -> L6
    L6:
        e = move-exception;
        Log.e("PlayCore", "Unable to format " + r4, e);
        r4 = r4 + " [" + TextUtils.join(", ", r5) + "]";
    L9:
        return r3 + " : " + r4;
    }

    public final void b(String r3, Object... r4) {
        if (Log.isLoggable("PlayCore", 5) == false) goto L6;
        Log.w("PlayCore", a(this.f1580a, r3, r4));
        return;
    }

    public final void a(String r3, Object... r4) {
        if (Log.isLoggable("PlayCore", 4) == false) goto L6;
        Log.i("PlayCore", a(this.f1580a, r3, r4));
        return;
    }
}
