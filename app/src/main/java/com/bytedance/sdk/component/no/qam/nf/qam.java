package com.bytedance.sdk.component.no.qam.nf;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.bytedance.sdk.component.no.qam.no;
import com.bytedance.sdk.component.no.qam.qam.jdl;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    public static boolean jdl() {
        jdl r3 = no.wc().lej();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3.lej()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean lej() {
        jdl r3 = no.wc().lej();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3.sh()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    private static long nf(int r12, Context r13) {
        if (r13 == null) goto L4;
        Runtime r14 = Runtime.getRuntime();
        long r3 = r14.freeMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        long r6 = (r14.maxMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) - (r14.totalMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        if (r6 <= 0) goto L8;
        long r4 = ((r3 + r6) - 10) / 2;
        if (r4 > 2) goto L20;
        return 1;
    L20:
        if (r4 > 10) goto L24;
        return Math.min(r12, 10);
    L24:
        return Math.min(r4 * 10, r12);
    L8:
        if (r3 > 2) goto L11;
        return 1;
    L11:
        if (r3 > 10) goto L15;
        return Math.min(r12, 10);
    L15:
        return Math.min((r3 / 2) * 10, r12);
    L4:
        return r12;
    }

    public static long qam(int r3, Context r4) {
        return nf(r3, r4);
    }

    public static boolean sh() {
        jdl r3 = no.wc().lej();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3.jdl()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean wc() {
        jdl r3 = no.wc().lej();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3.wc()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean qam() {
        jdl r3 = no.wc().lej();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3.qam()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean nf() {
        jdl r3 = no.wc().lej();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3.nf()) == true) goto L10;
        return true;
    L10:
        return false;
    }
}
