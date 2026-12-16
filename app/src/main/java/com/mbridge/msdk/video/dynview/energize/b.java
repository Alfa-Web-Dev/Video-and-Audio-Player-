package com.mbridge.msdk.video.dynview.energize;

import android.view.View;
import com.mbridge.msdk.video.dynview.c;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f57469a;

    private b() {
    }

    public static b a() {
        if (f57469a != null) goto L17;
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f57469a != null) goto L11;
        f57469a = new b();     // Catch: Throwable -> L9
    L11:
        b r3 = f57469a;     // Catch: Throwable -> L9
        monitor-exit(b.class);     // Catch: Throwable -> L9
        return r3;
    L17:
        return f57469a;
    }

    private void b(View r3, c r4) {
        new com.mbridge.msdk.video.dynview.wrapper.b().b(r3, r4);
    }

    private void c(View r3, c r4, Map<String, Object> r5) {
        new com.mbridge.msdk.video.dynview.wrapper.b().a(r3, r4, r5);
    }

    private void b(View r3, c r4, Map<String, Object> r5) {
        new com.mbridge.msdk.video.dynview.wrapper.b().b(r3, r4, r5);
    }

    public void a(View r3, c r4, Map<String, Object> r5) {
        if (r4 == null) goto L25;
        int r6 = r4.g();
        if (r6 != 1) goto L7;
        a(r3, r5);
        return;
    L7:
        if (r6 != 2) goto L9;
        c(r3, r4, r5);
        return;
    L9:
        if (r6 != 3) goto L11;
        b(r3, r4);
        return;
    L11:
        if (r6 != 4) goto L13;
        b(r3, r4, r5);
        return;
    L13:
        if (r6 == 5) goto L15;
        return;
    L15:
        a(r3, r4);
        return;
    }

    private void a(View r3, c r4) {
        new com.mbridge.msdk.video.dynview.wrapper.b().a(r3, r4);
    }

    private void a(View r3, Map<String, Object> r4) {
        new com.mbridge.msdk.video.dynview.wrapper.b().a(r3, r4);
    }
}
