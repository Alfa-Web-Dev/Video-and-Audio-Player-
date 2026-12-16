package com.mbridge.msdk.config.component.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
class b extends SQLiteOpenHelper {
    public b(Context r4) {
        super(r4, "component_data.db", null, 1);
    }

    private void a(SQLiteDatabase r3) {
        ArrayList<String> r4 = c.a("CREATE_");
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.isEmpty() == true) goto L12;
        Iterator<String> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        r3.execSQL(r5.next());
        goto L8
    L13:
        return;
    }

    private void b(SQLiteDatabase r3) {
        ArrayList<String> r4 = c.a("DROP_");
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.isEmpty() == true) goto L12;
        Iterator<String> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        r3.execSQL(r5.next());
        goto L8
    L13:
        return;
    }

    private boolean c(SQLiteDatabase r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.isOpen() == true) goto L6;
        return false;
    L6:
        if (r3.isReadOnly() == true) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r3) {
        if (c(r3) == false) goto L6;
        a(r3);
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
        super.onDowngrade(r3, r4, r5);
        if (c(r3) == false) goto L6;
        b(r3);
        a(r3);
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
        if (c(r3) == false) goto L6;
        b(r3);
        a(r3);
        return;
    }
}
