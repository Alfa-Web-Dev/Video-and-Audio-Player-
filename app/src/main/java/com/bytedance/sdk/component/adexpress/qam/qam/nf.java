package com.bytedance.sdk.component.adexpress.qam.qam;

import android.content.ContentValues;
import android.database.Cursor;

/* JADX INFO: loaded from: classes2.dex */
public interface nf {
    int qam(String r3, ContentValues r4, String r5, String[] r6);

    int qam(String r3, String r4, String[] r5);

    Cursor qam(String r3, String[] r4, String r5, String[] r6, String r7, String r8, String r9);

    void qam(String r3, ContentValues r4);
}
