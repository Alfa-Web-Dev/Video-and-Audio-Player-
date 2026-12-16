package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ThumbnailStreamOpener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final FileService f24610f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileService f24611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThumbnailQuery f24612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayPool f24613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ContentResolver f24614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f24615e;

    static {
        f24610f = new FileService();
    }

    ThumbnailStreamOpener(List r7, ThumbnailQuery r8, ArrayPool r9, ContentResolver r10) {
        this(r7, f24610f, r8, r9, r10);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x001b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:28), block:B:11:0x001b */
    private String b(Uri r7) {
        Cursor r3 = null;
        Cursor r4 = this.f24612b.a(r7);     // Catch: Throwable -> L17 SecurityException -> L19
        if (r4 != null) goto L32;
    L14:
        if (r4 == null) goto L16;
        r4.close();
    L16:
        return null;
    L32:
    L12:
        e = e;
    L23:
        if (Log.isLoggable("ThumbStreamOpener", 3) == false) goto L25;
        Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + r7, e);     // Catch: Throwable -> L10
    L25:
        if (r4 == null) goto L27;
        r4.close();
    L27:
        return null;
    L6:
        if (r4.moveToFirst() == false) goto L14;
        String r8 = r4.getString(0);     // Catch: Throwable -> L10 SecurityException -> L12
        r4.close();
        return r8;
    L10:
        th = th;
        r3 = r2;
    L28:
        if (r3 == null) goto L30;
        r3.close();
    L30:
        throw th;
    L19:
        e = e;
        r4 = null;
    L17:
        th = th;
        goto L28
    }

    private boolean c(File r5) {
        if (this.f24611a.a(r5) == true) goto L5;
        return false;
    L5:
        if (0 >= this.f24611a.c(r5)) goto L10;
        return true;
    L10:
        return false;
    }

    int a(Uri r6) {
        InputStream r3 = null;
        r3 = this.f24614d.openInputStream(r6);     // Catch: Throwable -> L7 Throwable -> L9 IOException -> L11
        int r7 = ImageHeaderParserUtils.b(this.f24615e, r3, this.f24613c);     // Catch: Throwable -> L7 Throwable -> L9 IOException -> L11
        if (r3 != null) goto L26;
    L6:
        return r7;
    L26:
        r3.close();     // Catch: IOException -> L23
    L7:
        th = move-exception;
        if (0 != 0) goto L28;
    L22:
        throw th;
    L28:
        r3.close();     // Catch: IOException -> L24
    L9:
        e = move-exception;
        if (Log.isLoggable("ThumbStreamOpener", 3) == false) goto L16;
        Log.d("ThumbStreamOpener", "Failed to open uri: " + r6, e);     // Catch: Throwable -> L7
    L16:
        if (r3 == null) goto L34;
        r3.close();     // Catch: IOException -> L25
        return -1;
    L35:
        return -1;
    L34:
        return -1;
    }

    public InputStream d(Uri r6) {
        String r3 = b(r6);
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        File r4 = this.f24611a.b(r3);
        if (c(r4) == true) goto L8;
        return null;
    L8:
        Uri r5 = Uri.fromFile(r4);
        return this.f24614d.openInputStream(r5);
    L11:
        e = move-exception;
        throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + r6 + " -> " + r5).initCause(e));
    }

    ThumbnailStreamOpener(List r3, FileService r4, ThumbnailQuery r5, ArrayPool r6, ContentResolver r7) {
        this.f24611a = r4;
        this.f24612b = r5;
        this.f24613c = r6;
        this.f24614d = r7;
        this.f24615e = r3;
    }
}
