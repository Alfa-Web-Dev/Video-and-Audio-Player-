package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public interface WebLoadListener {
    void onFailed(String r3, int r4, int r5, int r6, String r7, String r8);

    void onProgress(String r3, int r4, int r5, int r6, String r7, String r8);

    void onSucess(String r3, int r4, int r5, int r6, String r7, String r8);
}
