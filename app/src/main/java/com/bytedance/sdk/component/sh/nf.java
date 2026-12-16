package com.bytedance.sdk.component.sh;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public interface nf {
    long nf(String r3, String r4, ContentValues r5);

    int qam(String r3, ContentValues r4, String r5, String[] r6);

    int qam(String r3, String r4, String[] r5);

    long qam(String r3, String r4, ContentValues r5);

    Cursor qam(String r3, String[] r4, String r5, String[] r6, String r7, String r8, String r9);

    SQLiteDatabase wc();
}
