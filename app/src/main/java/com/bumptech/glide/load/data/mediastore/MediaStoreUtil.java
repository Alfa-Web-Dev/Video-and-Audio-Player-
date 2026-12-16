package com.bumptech.glide.load.data.mediastore;

import android.net.Uri;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaStoreUtil {
    public static boolean a(Uri r3) {
        if (c(r3) == true) goto L5;
        return false;
    L5:
        if (r3.getPathSegments().contains("picker") == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean b(Uri r3) {
        if (c(r3) == true) goto L5;
        return false;
    L5:
        if (f(r3) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean c(Uri r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT.equals(r3.getScheme()) == true) goto L6;
        return false;
    L6:
        if ("media".equals(r3.getAuthority()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public static boolean d(Uri r3) {
        if (c(r3) == true) goto L5;
        return false;
    L5:
        if (f(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean e(int r3, int r4) {
        if (r3 == Integer.MIN_VALUE) goto L11;
        if (r4 != Integer.MIN_VALUE) goto L6;
        return false;
    L6:
        if (r3 <= 512) goto L8;
        return false;
    L8:
        if (r4 > 384) goto L15;
        return true;
    L15:
        return false;
    L11:
        return false;
    }

    private static boolean f(Uri r3) {
        return r3.getPathSegments().contains("video");
    }
}
