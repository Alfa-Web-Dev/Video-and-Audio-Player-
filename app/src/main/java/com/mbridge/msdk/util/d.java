package com.mbridge.msdk.util;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static boolean a(SQLiteDatabase r3) {
        if (r3 != null) goto L12;
    L10:
        return false;
    L12:
        if (r3.isOpen() == false) goto L10;
        if (r3.isReadOnly() == true) goto L10;
        return true;
    }
}
