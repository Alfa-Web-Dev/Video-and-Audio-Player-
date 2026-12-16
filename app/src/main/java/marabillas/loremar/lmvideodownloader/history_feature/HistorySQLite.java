package marabillas.loremar.lmvideodownloader.history_feature;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class HistorySQLite extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f95511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SQLiteDatabase f95512b;

    public HistorySQLite(Context r4) {
        super(r4, "history.db", null, 1);
        this.f95511a = "visited_pages";
        this.f95512b = getWritableDatabase();     // Catch: Exception -> L5
        return;
    }

    public void a(VisitedPage r8) {
        ContentValues r3 = new ContentValues();
        r3.put("title", r8.f95514a);
        r3.put("link", r8.f95515b);
        r3.put("time", new SimpleDateFormat("yyyy MM dd HH mm ss SSS", Locale.getDefault()).format(Calendar.getInstance().getTime()));
        SQLiteDatabase r4 = this.f95512b;     // Catch: Exception -> L9 SQLiteException -> L11
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.update("visited_pages", r3, "link = '" + r8.f95515b + "'", null) > 0) goto L19;
        this.f95512b.insert("visited_pages", null, r3);     // Catch: Exception -> L9 SQLiteException -> L11
        return;
    L19:
        return;
    L11:
        e = move-exception;
        Log.d("Error ", e.toString());
        return;
    L9:
        e = move-exception;
        Log.d("Error ", e.toString());
    }

    public void d() {
        this.f95512b.execSQL("DELETE FROM visited_pages");     // Catch: Exception -> L4
        return;
    }

    public void e(String r5) {
        SQLiteDatabase r3 = this.f95512b;
        if (r3 == null) goto L9;
        r3.delete("visited_pages", "link = '" + r5 + "'", null);     // Catch: Exception -> L6
        return;
    L10:
        return;
    }

    public List h() {
        ArrayList r3 = new ArrayList();
        Cursor r4 = this.f95512b.query("visited_pages", new String[]{"title", "link"}, null, null, null, null, "time DESC");     // Catch: Throwable -> L9
    L5:
        if (r4.moveToNext() == false) goto L7;
        VisitedPage r5 = new VisitedPage();     // Catch: Throwable -> L9
        r5.f95514a = r4.getString(r4.getColumnIndex("title"));     // Catch: Throwable -> L9
        r5.f95515b = r4.getString(r4.getColumnIndex("link"));     // Catch: Throwable -> L9
        r3.add(r5);     // Catch: Throwable -> L9
        goto L5
    L7:
        r4.close();     // Catch: Throwable -> L9
    L8:
        return r3;
    }

    public List j(String r12) {
        ArrayList r3 = new ArrayList();
        Cursor r13 = this.f95512b.query("visited_pages", new String[]{"title", "link"}, "title LIKE '%" + r12 + "%'", null, null, null, "time DESC");     // Catch: Exception -> L9
    L5:
        if (r13.moveToNext() == false) goto L7;
        VisitedPage r4 = new VisitedPage();     // Catch: Exception -> L9
        r4.f95514a = r13.getString(r13.getColumnIndex("title"));     // Catch: Exception -> L9
        r4.f95515b = r13.getString(r13.getColumnIndex("link"));     // Catch: Exception -> L9
        r3.add(r4);     // Catch: Exception -> L9
        goto L5
    L7:
        r13.close();     // Catch: Exception -> L9
    L8:
        return r3;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r3) {
        r3.execSQL("CREATE TABLE visited_pages (title TEXT, link TEXT, time TEXT)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
    }
}
