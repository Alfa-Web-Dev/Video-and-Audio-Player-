package com.bytedance.sdk.openadsdk.gow;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    public static String qam() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0, ad_id TEXT , url_type INTEGER default 0, error_code TEXT ,error_msg TEXT )").toString();
    }

    public static void qam(SQLiteDatabase r3) throws SQLException {
        r3.execSQL("ALTER TABLE trackurl ADD COLUMN ad_id TEXT ");
        r3.execSQL("ALTER TABLE trackurl ADD COLUMN error_code TEXT ");
        r3.execSQL("ALTER TABLE trackurl ADD COLUMN error_msg TEXT ");
        r3.execSQL("ALTER TABLE trackurl ADD COLUMN url_type INTEGER default 0");
    }
}
