package com.google.android.gms.auth;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class CookieUtil {
    private CookieUtil() {
    }

    @NonNull
    public static String getCookieUrl(@NonNull String r3, @Nullable Boolean r4) {
        Preconditions.checkNotEmpty(r3);
        if (true == zza(r4)) goto L5;
        String r5 = "http";
    L7:
        return r5 + "://" + r3;
    L5:
        r5 = "https";
        goto L7
    }

    @NonNull
    public static String getCookieValue(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable Boolean r7, @Nullable Boolean r8, @Nullable Long r9) {
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        StringBuilder r10 = new StringBuilder(r3);
        r10.append('=');
        if (TextUtils.isEmpty(r4) == true) goto L9;
        r10.append(r4);
    L9:
        if (zza(r7) == false) goto L12;
        r10.append(";HttpOnly");
    L12:
        if (zza(r8) == false) goto L15;
        r10.append(";Secure");
    L15:
        if (TextUtils.isEmpty(r5) == true) goto L18;
        r10.append(";Domain=");
        r10.append(r5);
    L18:
        if (TextUtils.isEmpty(r6) == true) goto L20;
        r10.append(";Path=");
        r10.append(r6);
    L20:
        if (r9 == null) goto L25;
        if (r9.longValue() <= 0) goto L25;
        r10.append(";Max-Age=");
        r10.append(r9);
    L25:
        if (TextUtils.isEmpty(null) == true) goto L28;
        r10.append(";Priority=null");
    L28:
        if (TextUtils.isEmpty(null) == true) goto L31;
        r10.append(";SameSite=null");
    L31:
        if (zza(null) == false) goto L34;
        r10.append(";SameParty");
    L34:
        return r10.toString();
    }

    private static boolean zza(@Nullable Boolean r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.booleanValue() == false) goto L9;
        return true;
    L9:
        return false;
    }
}
