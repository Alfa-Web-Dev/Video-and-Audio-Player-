package com.google.android.play.core.splitinstall;

import android.util.Log;
import org.xmlpull.v1.XmlPullParser;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes4.dex */
final class zzbg {
    static final zzk a(XmlPullParser r5, zzi r6) {
    L42:
    L39:
        e = move-exception;
        Log.e("SplitInstall", "Error while parsing splits.xml", e);
        return null;
    L3:
        if (r5.next() == 1) goto L37;
        if (r5.getEventType() != 2) goto L42;
        if (r5.getName().equals("splits") == false) goto L8;
    L10:
        if (r5.next() == 3) goto L42;
        if (r5.getEventType() != 2) goto L10;
        if (r5.getName().equals("module") == true) goto L15;
        c(r5, r6);     // Catch: Throwable -> L39
        goto L10
    L15:
        String r3 = b("name", r5, r6);     // Catch: Throwable -> L39
        if (r3 != null) goto L18;
        c(r5, r6);     // Catch: Throwable -> L39
    L18:
        if (r5.next() == 3) goto L10;
        if (r5.getEventType() != 2) goto L18;
        if (r5.getName().equals(IjkMediaMeta.IJKM_KEY_LANGUAGE) == false) goto L23;
    L25:
        if (r5.next() == 3) goto L18;
        if (r5.getEventType() != 2) goto L25;
        if (r5.getName().equals("entry") == true) goto L30;
        c(r5, r6);     // Catch: Throwable -> L39
        goto L25
    L30:
        String r4 = b("key", r5, r6);     // Catch: Throwable -> L39
        String r7 = b("split", r5, r6);     // Catch: Throwable -> L39
        c(r5, r6);     // Catch: Throwable -> L39
        if (r4 == null) goto L25;
        if (r7 == null) goto L25;
        r6.a(r3, r4, r7);     // Catch: Throwable -> L39
        goto L25
    L23:
        c(r5, r6);     // Catch: Throwable -> L39
        goto L18
    L8:
        c(r5, r6);     // Catch: Throwable -> L39
        goto L42
    L37:
        return r6.b();
    }

    private static final String b(String r3, XmlPullParser r4, zzi r5) {
        int r6 = 0;
    L4:
        if (r6 >= r4.getAttributeCount()) goto L10;
        if (r4.getAttributeName(r6).equals(r3) == true) goto L8;
        r6 = r6 + 1;
        goto L4
    L8:
        return r4.getAttributeValue(r6);
    L10:
        return null;
    }

    private static final void c(XmlPullParser r3, zzi r4) {
        int r5 = 1;
    L3:
        if (r5 == 0) goto L11;
        int r6 = r3.next();
        if (r6 != 2) goto L7;
        r5 = r5 + 1;
        goto L3
    L7:
        if (r6 != 3) goto L3;
        r5 = r5 - 1;
        goto L3
    }
}
