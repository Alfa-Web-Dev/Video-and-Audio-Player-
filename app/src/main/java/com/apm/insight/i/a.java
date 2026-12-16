package com.apm.insight.i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.apm.insight.runtime.o;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile UUID f24040a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f24041b = "";

    static {
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    private a(Context r3) {
        if (f24040a == null) goto L5;
        return;
    L5:
        monitor-enter(a.class);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (f24040a != null) goto L21;
        String r4 = o.a().c();     // Catch: Throwable -> L12
        if (r4 == null) goto L31;
        f24040a = UUID.fromString(r4);     // Catch: Throwable -> L12
        goto L21
    L31:
        String r5 = Settings.Secure.getString(r3.getContentResolver(), "android_id");     // Catch: Throwable -> L16
    L29:
        if (r5 == null) goto L19;
        f24040a = UUID.nameUUIDFromBytes(r5.getBytes("utf8"));     // Catch: Throwable -> L26
    L28:
        goto L33
    L19:
        f24040a = UUID.randomUUID();     // Catch: Throwable -> L26
    L33:
        o.a().b(f24040a.toString());     // Catch: Throwable -> L27
    L16:
        r5 = null;
    L21:
        monitor-exit(a.class);     // Catch: Throwable -> L12
    }

    public static synchronized String a(Context r3) {
        monitor-enter(a.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(f24041b) == false) goto L11;
        new a(r3);     // Catch: Throwable -> L9
        UUID r4 = f24040a;     // Catch: Throwable -> L9
        if (r4 == null) goto L11;
        f24041b = r4.toString();     // Catch: Throwable -> L9
    L11:
        String r5 = f24041b;     // Catch: Throwable -> L9
        monitor-exit(a.class);
        return r5;
    }
}
