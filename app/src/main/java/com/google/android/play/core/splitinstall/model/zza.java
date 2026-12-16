package com.google.android.play.core.splitinstall.model;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f34763a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f34764b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f34765c = null;

    static {
        HashMap r3 = new HashMap();
        f34763a = r3;
        HashMap r4 = new HashMap();
        f34764b = r4;
        r3.put(-1, "Too many sessions are running for current app, existing sessions must be resolved first.");
        r3.put(-2, "A requested module is not available (to this user/device, for the installed apk).");
        r3.put(-3, "Request is otherwise invalid.");
        r3.put(-4, "Requested session is not found.");
        r3.put(-5, "Split Install API is not available.");
        r3.put(-6, "Network error: unable to obtain split details.");
        r3.put(-7, "Download not permitted under current device circumstances (e.g. in background).");
        r3.put(-8, "Requested session contains modules from an existing active session and also new modules.");
        r3.put(-9, "Service handling split install has died.");
        r3.put(-10, "Install failed due to insufficient storage.");
        r3.put(-11, "Signature verification error when invoking SplitCompat.");
        r3.put(-12, "Error in SplitCompat emulation.");
        r3.put(-13, "Error in copying files for SplitCompat.");
        r3.put(-14, "The Play Store app is either not installed or not the official version.");
        r3.put(-15, "The app is not owned by any user on this device. An app is \"owned\" if it has been acquired from Play.");
        r3.put(-16, "The download is too large to start over the current connection.");
        r3.put(-100, "Unknown error processing split install.");
        r4.put(-1, "ACTIVE_SESSIONS_LIMIT_EXCEEDED");
        r4.put(-2, "MODULE_UNAVAILABLE");
        r4.put(-3, "INVALID_REQUEST");
        r4.put(-4, "DOWNLOAD_NOT_FOUND");
        r4.put(-5, "API_NOT_AVAILABLE");
        r4.put(-6, "NETWORK_ERROR");
        r4.put(-7, "ACCESS_DENIED");
        r4.put(-8, "INCOMPATIBLE_WITH_EXISTING_SESSION");
        r4.put(-9, "SERVICE_DIED");
        r4.put(-10, "INSUFFICIENT_STORAGE");
        r4.put(-11, "SPLITCOMPAT_VERIFICATION_ERROR");
        r4.put(-12, "SPLITCOMPAT_EMULATION_ERROR");
        r4.put(-13, "SPLITCOMPAT_COPY_ERROR");
        r4.put(-14, "PLAY_STORE_NOT_FOUND");
        r4.put(-15, "APP_NOT_OWNED");
        r4.put(-16, "DOWNLOAD_TOO_LARGE");
        r4.put(-100, "INTERNAL_ERROR");
        f34765c = new HashMap();
        Iterator r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry r6 = (Map.Entry) r5.next();
        f34765c.put((String) r6.getValue(), (Integer) r6.getKey());
        goto L4
    }

    public static int a(String r3) {
        Integer r4 = (Integer) f34765c.get(r3);
        if (r4 == null) goto L7;
        return r4.intValue();
    L7:
        throw new IllegalArgumentException(String.valueOf(r3).concat(" is unknown error."));
    }

    public static String b(int r3) {
        Map r4 = f34763a;
        Integer r5 = Integer.valueOf(r3);
        if (r4.containsKey(r5) == false) goto L9;
        Map r6 = f34764b;
        if (r6.containsKey(r5) == true) goto L8;
        return "";
    L8:
        return ((String) r4.get(r5)) + " (https://developer.android.com/reference/com/google/android/play/core/splitinstall/model/SplitInstallErrorCode.html#" + ((String) r6.get(r5)) + ")";
    L9:
        return "";
    }
}
