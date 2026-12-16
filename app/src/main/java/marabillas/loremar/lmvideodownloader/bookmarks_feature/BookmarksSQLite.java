package marabillas.loremar.lmvideodownloader.bookmarks_feature;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes7.dex */
public class BookmarksSQLite extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f94065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SQLiteDatabase f94066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OnBookmarkPositionChangedListener f94067c;

    public interface OnBookmarkPositionChangedListener {
        void a(int r3, int r4);
    }

    public BookmarksSQLite(Context r4) {
        super(r4, "bookmarks.db", null, 1);
        this.f94065a = r4.getResources().getString(R.string.bookmarks_root_folder);
        this.f94066b = getWritableDatabase();
    }

    private void D(String r7, String r8) {
        Cursor r3 = p(r8);
    L4:
        if (r3.moveToNext() == false) goto L8;
        int r4 = r3.getInt(0);
        String r5 = r7 + "_" + r4;
        String r6 = r8 + "_" + r4;
        this.f94066b.execSQL("ALTER TABLE " + r5 + " RENAME TO " + r6);
        D(r5, r6);
        if (r5.equals(this.f94065a) == false) goto L4;
        this.f94065a = r6;
        goto L4
    }

    private void g(String r13, int r14) {
        if (q(r13, r14).equals("folder") == false) goto L5;
        h(r13 + "_" + r14);
    L5:
        int r3 = r14 + 1;
    L7:
        if (r3 > DatabaseUtils.queryNumEntries(this.f94066b, r13)) goto L16;
        String r5 = r13;
        Cursor r15 = this.f94066b.query(r5, new String[]{"type"}, "oid = " + r3, null, null, null, null);
        if (r15.moveToNext() == false) goto L15;
        if (r15.getString(r15.getColumnIndex("type")).equals("folder") == false) goto L15;
        String r4 = r5 + "_" + r3;
        StringBuilder r6 = new StringBuilder();
        r6.append(r5);
        r6.append("_");
        r6.append(r3 - 1);
        String r7 = r6.toString();
        this.f94066b.execSQL("ALTER TABLE " + r4 + " RENAME TO " + r7);
        D(r4, r7);
        if (r4.equals(this.f94065a) == false) goto L15;
        this.f94065a = r7;
    L15:
        r15.close();
        this.f94067c.a(r3, r3 - 1);
        r3 = r3 + 1;
        r13 = r5;
        goto L7
    L16:
        String r8 = r13;
        this.f94066b.execSQL("DELETE FROM " + r8 + " WHERE oid = " + r14);
        this.f94066b.execSQL("VACUUM");
        this.f94067c.a(r14, -1);
    }

    private void h(String r5) {
        Cursor r3 = p(r5);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.moveToNext() == false) goto L7;
        h(r5 + "_" + r3.getInt(0));
        goto L5
    L7:
        this.f94066b.execSQL("DROP TABLE " + r5);
        r3.close();
    }

    private String q(String r10, int r11) {
        Cursor r12 = this.f94066b.query(r10, new String[]{"type"}, "oid = " + r11, null, null, null, null);     // Catch: Exception -> L5
        r12.moveToNext();     // Catch: Exception -> L5
        String r13 = r12.getString(r12.getColumnIndex("type"));     // Catch: Exception -> L5
        r12.close();     // Catch: Exception -> L5
        return r13;
    L5:
        return "";
    }

    public void B(int r4, String r5) {
        this.f94066b.execSQL("UPDATE " + this.f94065a + " SET title = '" + r5 + "' WHERE oid = " + r4);
    }

    public void H(String r3) {
        this.f94065a = r3;
    }

    public void I(OnBookmarkPositionChangedListener r3) {
        this.f94067c = r3;
    }

    public void a(String r4, byte[] r5, String r6, String r7) {
        ContentValues r3 = new ContentValues();
        r3.put("type", "link");
        r3.put("icon", r5);
        r3.put("title", r6);
        r3.put("link", r7);
        this.f94066b.insert(r4, null, r3);
    }

    public void b(byte[] r3, String r4, String r5) {
        a(this.f94065a, r3, r4, r5);
    }

    public void c(String r9) {
        Cursor r3 = n();
        if (r3 == null) goto L6;
        r(r3.getCount() + 1, "folder", null, r9, null);
        r3.close();
        return;
    }

    public void d(String r15, String r16) {
        Cursor r7 = this.f94066b.query(r15, new String[]{"oid", "type", "icon", "title", "link"}, null, null, null, null, null);
    L4:
        if (r7.moveToNext() == false) goto L9;
        if (r7.getString(r7.getColumnIndex("type")).equals("folder") == true) goto L7;
        a(r16, r7.getBlob(r7.getColumnIndex("icon")), r7.getString(r7.getColumnIndex("title")), r7.getString(r7.getColumnIndex("link")));
        goto L4
    L7:
        Cursor r9 = p(r16);
        int r3 = r9.getCount() + 1;
        t(r16, r3, "folder", null, r7.getString(r7.getColumnIndex("title")), null);
        r9.close();
        d(r15 + "_" + r7.getInt(0), r16 + "_" + r3);
        goto L4
    L9:
        r7.close();
    }

    public void e(int r3) {
        g(this.f94065a, r3);
    }

    public Cursor k() {
        return this.f94066b.query(this.f94065a, null, null, null, null, null, null);
    }

    public SQLiteDatabase l() {
        return this.f94066b;
    }

    public String m() {
        return this.f94065a;
    }

    public Cursor n() {
        return this.f94066b.query(this.f94065a, new String[]{"oid", "title"}, "type = 'folder'", null, null, null, null);
    L4:
        return null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r3) {
        r3.execSQL("CREATE TABLE bookmarks (type TEXT, icon BLOB, title TEXT, link TEXT);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
    }

    public Cursor p(String r9) {
        return this.f94066b.query(r9, new String[]{"oid", "title"}, "type = 'folder'", null, null, null, null);
    L4:
        return null;
    }

    public void r(int r8, String r9, byte[] r10, String r11, String r12) {
        t(this.f94065a, r8, r9, r10, r11, r12);
    }

    public void t(String r17, int r18, String r19, byte[] r20, String r21, String r22) {
        int r12 = (int) DatabaseUtils.queryNumEntries(this.f94066b, r17);
    L4:
        if (r12 < r18) goto L17;
        Cursor r3 = this.f94066b.query(r17, new String[]{"type"}, "oid = " + r12, null, null, null, null);
        if (r3.moveToNext() == true) goto L8;
    L10:
        r3.close();
        this.f94066b.execSQL("UPDATE " + r17 + " SET oid = oid + 1 WHERE oid = " + r12);     // Catch: Exception -> L22
    L12:
        OnBookmarkPositionChangedListener r4 = this.f94067c;
        if (r4 == null) goto L15;
        r4.a(r12, r12 + 1);
    L15:
        r12 = r12 - 1;
        goto L4
    L8:
        if (r3.getString(r3.getColumnIndex("type")).equals("folder") == false) goto L10;
        String r5 = r17 + "_" + r12;
        String r6 = r17 + "_" + (r12 + 1);
        this.f94066b.execSQL("ALTER TABLE " + r5 + " RENAME TO " + r6);
        D(r5, r6);
        goto L10
    L17:
        if (r19.equals("folder") == true) goto L24;
        ContentValues r7 = new ContentValues();
        r7.put("oid", Integer.valueOf(r18));
        r7.put("type", r19);
        r7.put("icon", r20);
        r7.put("title", r21);
        r7.put("link", r22);
        this.f94066b.insert(r17, null, r7);
        return;
    L24:
        this.f94066b.execSQL("INSERT INTO " + r17 + " (oid, type, title) VALUES (" + r18 + ", '" + r19 + "', '" + r21 + "')");     // Catch: SQLException -> L23
        SQLiteDatabase r8 = this.f94066b;     // Catch: SQLException -> L23
        StringBuilder r9 = new StringBuilder();     // Catch: SQLException -> L23
        r9.append("CREATE TABLE ");     // Catch: SQLException -> L23
        r9.append(r17);     // Catch: SQLException -> L23
        r9.append("_");     // Catch: SQLException -> L23
        r9.append(r18);     // Catch: SQLException -> L23
        r9.append(" (type TEXT, icon BLOB, title TEXT, link TEXT);");     // Catch: SQLException -> L23
        r8.execSQL(r9.toString());     // Catch: SQLException -> L23
        return;
    }

    public void y(String r10, int r11, int r12) {
        Cursor r13 = this.f94066b.query(r10, null, "oid = " + r11, null, null, null, null);
        r13.moveToNext();
        r(r12, r13.getString(r13.getColumnIndex("type")), r13.getBlob(r13.getColumnIndex("icon")), r13.getString(r13.getColumnIndex("title")), r13.getString(r13.getColumnIndex("link")));
        if (r10.equals(this.f94065a) == false) goto L10;
        if (r11 < r12) goto L10;
        if (r13.getString(r13.getColumnIndex("type")).equals("folder") == false) goto L8;
        d(r10 + "_" + r11, this.f94065a + "_" + r12);
    L8:
        g(r10, r11 + 1);
    L13:
        r13.close();
        return;
    L10:
        if (r13.getString(r13.getColumnIndex("type")).equals("folder") == false) goto L12;
        d(r10 + "_" + r11, this.f94065a + "_" + r12);
    L12:
        g(r10, r11);
        goto L13
    }
}
