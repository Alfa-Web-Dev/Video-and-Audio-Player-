package com.mbridge.msdk.config.component.load.downloader.database;

import android.content.ContentValues;
import android.database.Cursor;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f52218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f52219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f52220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f52221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f52222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f52223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f52224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f52225i;

    private b() {
    }

    public void a(long r3) {
        this.f52218b = r3;
    }

    public long b() {
        return this.f52218b;
    }

    public String c() {
        return this.f52220d;
    }

    public void d(String r3) {
        this.f52217a = r3;
    }

    public String e() {
        return this.f52217a;
    }

    public int f() {
        return this.f52224h;
    }

    public long g() {
        return this.f52222f;
    }

    public long h() {
        return this.f52221e;
    }

    public long i() {
        return this.f52219c;
    }

    public void a(int r3) {
        this.f52224h = r3;
    }

    public void b(String r3) {
        this.f52220d = r3;
    }

    public void c(long r3) {
        this.f52221e = r3;
    }

    public void d(long r3) {
        this.f52219c = r3;
    }

    public String a() {
        return this.f52225i;
    }

    public void b(long r3) {
        this.f52222f = r3;
    }

    public void c(String r3) {
        this.f52223g = r3;
    }

    public String d() {
        return this.f52223g;
    }

    public void a(String r3) {
        this.f52225i = r3;
    }

    public static b a(String r3, String r4, long r5, long r6, long r7, long r9, String r11, int r12, String r13) {
        b r8 = new b();
        r8.b(r3);
        r8.d(r4);
        r8.b(r9);
        r8.a(r5);
        r8.d(r6);
        r8.c(r7);
        r8.a(r11);
        r8.a(r12);
        r8.c(r13);
        return r8;
    }

    public static b a(Cursor r9) {
        b r3 = new b();
        r9.moveToFirst();
        String[] r4 = r9.getColumnNames();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L57;
        String r7 = r4[r6];
        int r8 = r9.getColumnIndex(r7);
        byte r10 = -1;
        if (r8 == (-1)) goto L56;
        r7.getClass();
        switch(r7.hashCode()) {
            case -1268298384: goto L42;
            case -892481550: goto L38;
            case -735662143: goto L34;
            case -735564899: goto L30;
            case -389131437: goto L26;
            case 84303: goto L22;
            case 107902: goto L18;
            case 363785900: goto L14;
            case 1369213417: goto L10;
            default: goto L45;
        };
    L45:
        switch(r10) {
            case 0: goto L55;
            case 1: goto L54;
            case 2: goto L53;
            case 3: goto L52;
            case 4: goto L51;
            case 5: goto L50;
            case 6: goto L49;
            case 7: goto L48;
            case 8: goto L47;
            default: goto L56;
        };
    L47:
        r3.a(r9.getLong(r8));
        goto L56
    L48:
        r3.c(r9.getLong(r8));
        goto L56
    L49:
        r3.c(r9.getString(r8));
        goto L56
    L50:
        r3.b(r9.getString(r8));
        goto L56
    L51:
        r3.a(r9.getString(r8));
        goto L56
    L52:
        r3.b(r9.getLong(r8));
        goto L56
    L53:
        r3.d(r9.getString(r8));
        goto L56
    L54:
        r3.a(r9.getInt(r8));
        goto L56
    L55:
        r3.d(r9.getLong(r8));
        goto L56
    L10:
        if (r7.equals("createTime") == false) goto L45;
        r10 = 8;
        goto L45
    L14:
        if (r7.equals("touchTime") == false) goto L45;
        r10 = 7;
        goto L45
    L18:
        if (r7.equals("md5") == false) goto L45;
        r10 = 6;
        goto L45
    L22:
        if (r7.equals(DataTypes.OBJ_URL) == false) goto L45;
        r10 = 5;
        goto L45
    L26:
        if (r7.equals(DataTypes.OBJ_CONTENT_TYPE) == false) goto L45;
        r10 = 4;
        goto L45
    L30:
        if (r7.equals("fileSize") == false) goto L45;
        r10 = 3;
        goto L45
    L34:
        if (r7.equals("filePath") == false) goto L45;
        r10 = 2;
        goto L45
    L38:
        if (r7.equals("status") == false) goto L45;
        r10 = 1;
        goto L45
    L42:
        if (r7.equals("successTime") == false) goto L45;
        r10 = 0;
    L56:
        r6 = r6 + 1;
        goto L3
    L57:
        return r3;
    }

    public static ContentValues a(b r3) {
        ContentValues r4 = new ContentValues();
        r4.put(DataTypes.OBJ_URL, r3.c());
        r4.put("filePath", r3.e());
        r4.put("fileSize", Long.valueOf(r3.g()));
        r4.put("touchTime", Long.valueOf(r3.h()));
        r4.put("createTime", Long.valueOf(r3.b()));
        r4.put("successTime", Long.valueOf(r3.i()));
        r4.put("md5", r3.d());
        r4.put("status", Integer.valueOf(r3.f()));
        return r4;
    }
}
