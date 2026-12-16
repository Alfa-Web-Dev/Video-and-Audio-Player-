package com.bytedance.sdk.component.no.qam.qam.qam;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    public static void qam(Context r3, String r4, ContentValues r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        qam.qam(r3).qam().qam(r4, null, r5);     // Catch: Throwable -> L8
        return;
    L13:
        return;
    }

    public static void qam(Context r3, String r4, List<com.bytedance.sdk.component.no.qam.sh.qam> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        qam.qam(r3).qam().qam(r4, null, r5);     // Catch: Throwable -> L8
        return;
    L13:
        return;
    }

    public static int qam(Context r3, String r4, String r5, String[] r6) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return 0;
    L8:
        return qam.qam(r3).qam().qam(r4, r5, r6);
    L7:
        return 0;
    }

    public static int qam(Context r3, String r4, ContentValues r5, String r6, String[] r7) {
        if (r5 != null) goto L5;
    L9:
        return 0;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        return qam.qam(r3).qam().qam(r4, r5, r6, r7);
    }

    public static Cursor qam(Context r8, String r9, String[] r10, String r11, String[] r12, String r13, String r14, String r15) {
        if (TextUtils.isEmpty(r9) == false) goto L8;
        return null;
    L8:
        return qam.qam(r8).qam().qam(r9, r10, r11, r12, null, null, r15);
    L7:
        return null;
    }

    public static void qam(Context r3, String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L10;
        qam.qam(r3).qam().qam(Uri.decode(r4));     // Catch: Throwable -> L7
        return;
    L11:
        return;
    }
}
