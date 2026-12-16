package com.bykv.vk.openvk.preload.geckox.logger;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
class DefaultLogger implements Logger {
    DefaultLogger() {
    }

    private static String formatMsgs(Object... r4) {
        if (r4 != null) goto L4;
        return "";
    L4:
        if (r4.length == 0) goto L20;
        StringBuilder r3 = new StringBuilder();
        int r5 = r4.length;
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L14;
        Object r7 = r4[r6];
        if (r7 == null) goto L11;
        r3.append(r7.toString());
    L12:
        r3.append(" ");
        r6 = r6 + 1;
        goto L7
    L11:
        r3.append(" null ");
        goto L12
    L14:
        return r3.toString();
    L20:
        return "";
    }

    @Override // com.bykv.vk.openvk.preload.geckox.logger.Logger
    public void d(String r3, Object... r4) {
        if (r4 != null) goto L8;
        Log.d(r3, "null");
        return;
    L8:
        Log.d(r3, formatMsgs(r4));     // Catch: Throwable -> L7
        return;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.logger.Logger
    public void e(String r3, String r4, Throwable r5) {
        Log.e(r3, r4, r5);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.logger.Logger
    public void w(String r3, String r4, Throwable r5) {
        Log.w(r3, r4, r5);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.logger.Logger
    public void w(String r3, String r4) {
        if (r4 != null) goto L4;
        r4 = "";
    L4:
        Log.w(r3, r4);
    }
}
