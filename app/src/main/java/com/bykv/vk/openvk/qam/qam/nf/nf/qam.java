package com.bykv.vk.openvk.qam.qam.nf.nf;

import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class qam {
    public static boolean a() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L6;
        return true;
    L6:
        return false;
    }
}
