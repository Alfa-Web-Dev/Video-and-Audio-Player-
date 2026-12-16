package com.google.android.play.core.install.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f34556a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f34557b = null;

    static {
        HashMap r3 = new HashMap();
        f34556a = r3;
        HashMap r4 = new HashMap();
        f34557b = r4;
        r3.put(-2, "An unknown error occurred.");
        r3.put(-3, "The API is not available on this device.");
        r3.put(-4, "The request that was sent by the app is malformed.");
        r3.put(-5, "The install is unavailable to this user or device.");
        r3.put(-6, "The download/install is not allowed, due to the current device state (e.g. low battery, low disk space, ...).");
        r3.put(-7, "The install/update has not been (fully) downloaded yet.");
        r3.put(-8, "The install is already in progress and there is no UI flow to resume.");
        r3.put(-9, "The Play Store app is either not installed or not the official version.");
        r3.put(-10, "The app is not owned by any user on this device. An app is \"owned\" if it has been acquired from Play.");
        r3.put(-100, "An internal error happened in the Play Store.");
        r4.put(-2, "ERROR_UNKNOWN");
        r4.put(-3, "ERROR_API_NOT_AVAILABLE");
        r4.put(-4, "ERROR_INVALID_REQUEST");
        r4.put(-5, "ERROR_INSTALL_UNAVAILABLE");
        r4.put(-6, "ERROR_INSTALL_NOT_ALLOWED");
        r4.put(-7, "ERROR_DOWNLOAD_NOT_PRESENT");
        r4.put(-8, "ERROR_INSTALL_IN_PROGRESS");
        r4.put(-100, "ERROR_INTERNAL_ERROR");
        r4.put(-9, "ERROR_PLAY_STORE_NOT_FOUND");
        r4.put(-10, "ERROR_APP_NOT_OWNED");
        r4.put(-100, "ERROR_INTERNAL_ERROR");
    }

    public static String a(int r3) {
        Map r4 = f34556a;
        Integer r5 = Integer.valueOf(r3);
        if (r4.containsKey(r5) == false) goto L9;
        Map r6 = f34557b;
        if (r6.containsKey(r5) == true) goto L8;
        return "";
    L8:
        return ((String) r4.get(r5)) + " (https://developer.android.com/reference/com/google/android/play/core/install/model/InstallErrorCode#" + ((String) r6.get(r5)) + ")";
    L9:
        return "";
    }
}
