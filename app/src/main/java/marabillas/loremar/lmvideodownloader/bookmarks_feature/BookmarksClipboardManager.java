package marabillas.loremar.lmvideodownloader.bookmarks_feature;

import android.database.Cursor;
import android.database.DatabaseUtils;

/* JADX INFO: loaded from: classes7.dex */
class BookmarksClipboardManager implements BookmarksSQLite.OnBookmarkPositionChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ClipBoard f94050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BookmarksSQLite f94051b;

    class ClipBoard {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f94052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f94053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f94054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        byte[] f94055d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f94056e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f94057f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f94058g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f94059h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ BookmarksClipboardManager f94060i;

        ClipBoard(BookmarksClipboardManager r3) {
            this.f94060i = r3;
        }
    }

    BookmarksClipboardManager(BookmarksSQLite r3) {
        this.f94051b = r3;
        r3.I(this);
    }

    private void i(int r10) {
        Cursor r3 = this.f94051b.l().query(this.f94051b.m(), null, "oid = " + r10, null, null, null, null);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.getCount() <= 0) goto L9;
        r3.moveToNext();
        ClipBoard r4 = new ClipBoard(this);
        this.f94050a = r4;
        r4.f94052a = this.f94051b.m();
        ClipBoard r5 = this.f94050a;
        r5.f94053b = r10;
        r5.f94054c = r3.getString(r3.getColumnIndex("type"));
        this.f94050a.f94055d = r3.getBlob(r3.getColumnIndex("icon"));
        this.f94050a.f94056e = r3.getString(r3.getColumnIndex("title"));
        this.f94050a.f94057f = r3.getString(r3.getColumnIndex("link"));
        r3.close();
        return;
    }

    @Override // marabillas.loremar.lmvideodownloader.bookmarks_feature.BookmarksSQLite.OnBookmarkPositionChangedListener
    public void a(int r3, int r4) {
        ClipBoard r5 = this.f94050a;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.f94053b != r3) goto L12;
        if (r4 <= 0) goto L9;
        r5.f94053b = r4;
        return;
    L9:
        this.f94050a = null;
        return;
    }

    void b(int r3) {
        i(r3);
        ClipBoard r4 = this.f94050a;
        r4.f94058g = false;
        r4.f94059h = true;
    }

    void c(int r3) {
        i(r3);
        ClipBoard r4 = this.f94050a;
        r4.f94058g = true;
        r4.f94059h = false;
    }

    ClipBoard d() {
        return this.f94050a;
    }

    boolean e() {
        if (this.f94050a != null) goto L6;
        return true;
    L6:
        return false;
    }

    boolean f() {
        if (this.f94050a.f94054c.equals("link") == true) goto L5;
        Cursor r3 = this.f94051b.n();
        boolean r4 = g(r3.getCount() + 1);
        r3.close();
        return r4;
    L5:
        return g(((int) DatabaseUtils.queryNumEntries(this.f94051b.l(), this.f94051b.m())) + 1);
    }

    boolean g(int r10) {
        ClipBoard r3 = this.f94050a;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.f94058g == true) goto L10;
        this.f94051b.r(r10, r3.f94054c, r3.f94055d, r3.f94056e, r3.f94057f);
        if (this.f94050a.f94054c.equals("folder") == false) goto L9;
        this.f94051b.d(this.f94050a.f94052a + "_" + this.f94050a.f94053b, this.f94051b.m() + "_" + r10);
    L9:
        return true;
    L10:
        this.f94051b.y(r3.f94052a, r3.f94053b, r10);
        this.f94050a = null;
        return true;
    }

    void h(ClipBoard r3) {
        this.f94050a = r3;
    }
}
