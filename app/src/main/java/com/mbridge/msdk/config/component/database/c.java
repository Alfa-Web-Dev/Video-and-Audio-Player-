package com.mbridge.msdk.config.component.database;

import com.mbridge.msdk.foundation.tools.q0;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    static final String CREATE_CLICK_TABLE = "CREATE TABLE IF NOT EXISTS ClickDB ( id INTEGER PRIMARY KEY AUTOINCREMENT, unitID TEXT, offerID TEXT, URL TEXT, bidToken TEXT, timestamp TEXT, timeout TEXT, jsonString TEXT )";
    static final String CREATE_FILE_TABLE = "CREATE TABLE IF NOT EXISTS FileDB ( id INTEGER PRIMARY KEY AUTOINCREMENT, URL TEXT, filePath TEXT, touchTime TEXT, fileSize TEXT, status TEXT, createTime TEXT, successTime TEXT, md5 TEXT, jsonString TEXT )";
    static final String CREATE_FREQUENCE_TABLE = "CREATE TABLE IF NOT EXISTS FrequenceDB ( id INTEGER PRIMARY KEY AUTOINCREMENT, offerID TEXT, timestamp TEXT, currentImpCount TEXT, maxImpCount TEXT, jsonString TEXT )";
    static final String CREATE_OFFER_TABLE = "CREATE TABLE IF NOT EXISTS OfferDB ( id INTEGER PRIMARY KEY AUTOINCREMENT, adType TEXT, unitId TEXT, placementId TEXT, requestId TEXT, bidToken TEXT, timestamp TEXT, plct TEXT, plctb TEXT, state TEXT, lrid TEXT, jsonString TEXT )";
    static final String CREATE_SETTING_TABLE = "CREATE TABLE IF NOT EXISTS SettingDB ( id INTEGER PRIMARY KEY AUTOINCREMENT, appID TEXT, unitID TEXT, type TEXT, timestamp TEXT, jsonString TEXT )";
    protected static final String DROP_TABLE_CLICK = "DROP TABLE IF EXISTS ClickDB";
    protected static final String DROP_TABLE_FILE = "DROP TABLE IF EXISTS FileDB";
    protected static final String DROP_TABLE_FREQUENCY = "DROP TABLE IF EXISTS FrequenceDB";
    protected static final String DROP_TABLE_OFFER = "DROP TABLE IF EXISTS OfferDB";
    protected static final String DROP_TABLE_SETTING = "DROP TABLE IF EXISTS SettingDB";
    protected static final String TABLE_CLICK_DB = "ClickDB";
    public static final String TABLE_FILE_DB = "FileDB";
    protected static final String TABLE_FREQUENCY_DB = "FrequenceDB";
    protected static final String TABLE_OFFER_DB = "OfferDB";
    protected static final String TABLE_SETTING_DB = "SettingDB";

    public c() {
    }

    protected static ArrayList<String> a(String r6) {
        ArrayList<String> r3 = new ArrayList();
        Field[] r4 = c.class.getDeclaredFields();     // Catch: Throwable -> L9
        int r5 = r4.length;     // Catch: Throwable -> L9
        int r7 = 0;
    L4:
        if (r7 >= r5) goto L12;
        Field r8 = r4[r7];     // Catch: Throwable -> L9
        if (r8.getName().startsWith(r6) == false) goto L11;
        r3.add(String.valueOf(r8.get(null)));     // Catch: Throwable -> L9
    L11:
        r7 = r7 + 1;
        goto L4
    L12:
        return r3;
    L9:
        th = move-exception;
        q0.b("ComponentTablesSQL", th.getMessage());
        return r3;
    }
}
