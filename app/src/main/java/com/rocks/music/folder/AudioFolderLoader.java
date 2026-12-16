package com.rocks.music.folder;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import android.util.SparseArray;
import androidx.loader.content.AsyncTaskLoader;
import androidx.loader.content.Loader;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002 \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u00040\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\t\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0003`\u0004H\u0003¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0003`\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0014\u001a\u00020\u000f2\u001e\u0010\u0013\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0018\u0010\u0011J\u000f\u0010\u0019\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0019\u0010\u0011J#\u0010\u001a\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0003`\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\nR\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010.\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00101\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\"\u00104\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010)\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R.\u00107\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010\u001cR6\u0010>\u001a$0:R \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u00040;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/rocks/music/folder/AudioFolderLoader;", "Landroidx/loader/content/AsyncTaskLoader;", "Ljava/util/ArrayList;", "Lcom/rocks/music/folder/FolderItem;", "Lkotlin/collections/ArrayList;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "d", "()Ljava/util/ArrayList;", "Landroid/net/Uri;", "contentUri", "c", "(Landroid/net/Uri;)Ljava/util/ArrayList;", "", "e", "()V", "f", "data", "a", "(Ljava/util/ArrayList;)V", "onStartLoading", "onStopLoading", "onReset", "onAbandon", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Z", "androidX", "", "", "[Ljava/lang/String;", "getPROJECTION_BUCKET", "()[Ljava/lang/String;", "setPROJECTION_BUCKET", "([Ljava/lang/String;)V", "PROJECTION_BUCKET", "getPROJECTION_BUCKET_Q", "setPROJECTION_BUCKET_Q", "PROJECTION_BUCKET_Q", "Ljava/lang/String;", "getSelection", "()Ljava/lang/String;", "setSelection", "(Ljava/lang/String;)V", "selection", "getSelection_Q", "setSelection_Q", "selection_Q", "getSortOrder", "setSortOrder", "sortOrder", "g", "Ljava/util/ArrayList;", "cached", CmcdData.STREAMING_FORMAT_HLS, "observerRegistered", "Landroidx/loader/content/Loader$ForceLoadContentObserver;", "Landroidx/loader/content/Loader;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/loader/content/Loader$ForceLoadContentObserver;", "forceLoadContentObserver", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioFolderLoader extends AsyncTaskLoader<ArrayList<FolderItem>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f63131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f63132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f63133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f63134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f63135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f63136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f63137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f63138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Loader.ForceLoadContentObserver f63139i;

    public AudioFolderLoader(Context r9) {
        Intrinsics.h(r9, "context");
        super(r9);
        this.f63132b = new String[]{" Distinct _id, COUNT(_data) AS totalFiles", "media_type", "_id", "parent", "_data", "_display_name", "count()"};
        this.f63133c = new String[]{"bucket_id", "media_type", "_id", "parent", "_data"};
        this.f63134d = "media_type = 2) GROUP BY (parent";
        this.f63135e = "media_type = 2 AND _size>0";
        this.f63136f = "_display_name ASC";
        this.f63139i = new Loader.ForceLoadContentObserver(this);
        if (Build.VERSION.SDK_INT < 29) goto L6;
        this.f63131a = true;
        return;
    }

    private final ArrayList c(Uri r13) {
        ArrayList r3 = new ArrayList();
        if (this.f63131a == false) goto L6;
        Cursor r14 = getContext().getContentResolver().query(r13, this.f63133c, this.f63135e, null, this.f63136f);     // Catch: Exception -> L63
    L7:
        if (r14 == null) goto L62;
        SparseArray r4 = new SparseArray();
        int r5 = r14.getColumnIndexOrThrow("_id");     // Catch: Throwable -> L18
        int r6 = r14.getColumnIndexOrThrow("_data");     // Catch: Throwable -> L18
        int r7 = r14.getColumnIndex("bucket_id");     // Catch: Throwable -> L18
        if (r14.moveToFirst() == true) goto L67;
    L53:
        r14.close();
        if (this.f63131a == false) goto L62;
        if (r4.size() <= 0) goto L62;
        int r15 = r4.size();
        int r8 = 0;
    L58:
        if (r8 >= r15) goto L62;
        r3.add(r4.valueAt(r8));
        r8 = r8 + 1;
    L67:
        String r9 = "";
        File r10 = null;
        if (this.f63131a == false) goto L37;
        int r11 = -1;
        if (r7 == (-1)) goto L22;
        r11 = r14.getInt(r7);     // Catch: Throwable -> L18 Exception -> L20
    L22:
        FolderItem r12 = (FolderItem) r4.get(r11);     // Catch: Throwable -> L18 Exception -> L20
        if (r12 != null) goto L36;
        String r16 = r14.getString(r6);     // Catch: Throwable -> L18 Exception -> L20
        if (r16 != null) goto L27;
    L30:
        if (r10 == null) goto L52;
        FolderItem r17 = new FolderItem();     // Catch: Throwable -> L18 Exception -> L20
        String r18 = r14.getString(r5);     // Catch: Throwable -> L18 Exception -> L20
        if (r18 == null) goto L35;
        r9 = r18;
    L35:
        r17.f63142c = r9;     // Catch: Throwable -> L18 Exception -> L20
        r17.f63146g = r16;     // Catch: Throwable -> L18 Exception -> L20
        r17.f63140a = r10.getName();     // Catch: Throwable -> L18 Exception -> L20
        r17.f63141b = r10.getPath();     // Catch: Throwable -> L18 Exception -> L20
        r17.f63143d = 1;     // Catch: Throwable -> L18 Exception -> L20
        r4.append(r11, r17);     // Catch: Throwable -> L18 Exception -> L20
    L52:
        if (r14.moveToNext() == true) goto L67;
    L27:
        if (r16.length() == 0) goto L30;
        r10 = new File(r16).getParentFile();     // Catch: Throwable -> L18 Exception -> L20
        goto L30
    L36:
        r12.f63143d++;     // Catch: Throwable -> L18 Exception -> L20
        goto L52
    L37:
        String r19 = r14.getString(r6);     // Catch: Throwable -> L18 Exception -> L20
        if (r19 != null) goto L40;
    L43:
        if (r10 == null) goto L52;
        FolderItem r20 = new FolderItem();     // Catch: Throwable -> L18 Exception -> L20
        String r21 = r14.getString(r5);     // Catch: Throwable -> L18 Exception -> L20
        if (r21 == null) goto L48;
        r9 = r21;
    L48:
        r20.f63142c = r9;     // Catch: Throwable -> L18 Exception -> L20
        r20.f63146g = r19;     // Catch: Throwable -> L18 Exception -> L20
        r20.f63140a = r10.getName();     // Catch: Throwable -> L18 Exception -> L20
        r20.f63141b = r10.getPath();     // Catch: Throwable -> L18 Exception -> L20
        r20.f63143d = r14.getInt(r14.getColumnIndexOrThrow("count()"));     // Catch: Throwable -> L18 Exception -> L20
        r3.add(r20);     // Catch: Throwable -> L18 Exception -> L20
        goto L52
    L40:
        if (r19.length() == 0) goto L43;
        r10 = new File(r19).getParentFile();     // Catch: Throwable -> L18 Exception -> L20
        goto L43
    L20:
        e = move-exception;
        Log.d("Error in Audio folder", e.toString());     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        r14.close();
        throw th;
    L6:
        r14 = getContext().getContentResolver().query(r13, this.f63132b, this.f63134d, null, this.f63136f);     // Catch: Exception -> L63
    L62:
        return r3;
    }

    private final ArrayList d() {
        Uri r3 = MediaStore.Files.getContentUri("external");
        Intrinsics.g(r3, "getContentUri(...)");
        return c(r3);
    }

    private final void e() {
        if (this.f63138h == true) goto L6;
        getContext().getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, false, this.f63139i);
        this.f63138h = true;
        return;
    }

    private final void f() {
        if (this.f63138h == false) goto L6;
        this.f63138h = false;
        getContext().getContentResolver().unregisterContentObserver(this.f63139i);
        return;
    }

    public void a(ArrayList r3) {
        if (isReset() == false) goto L5;
        return;
    L5:
        if (isStarted() == false) goto L9;
        this.f63137g = r3;
        super.deliverResult(r3);
        return;
    }

    public ArrayList b() {
        return d();
    }

    @Override // androidx.loader.content.Loader
    public /* bridge */ /* synthetic */ void deliverResult(Object r3) {
        a((ArrayList) r3);
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public /* bridge */ /* synthetic */ ArrayList<FolderItem> loadInBackground() {
        return b();
    }

    @Override // androidx.loader.content.Loader
    protected void onAbandon() {
        super.onAbandon();
        f();
    }

    @Override // androidx.loader.content.Loader
    protected void onReset() {
        super.onReset();
        onStopLoading();
        this.f63137g = null;
        f();
    }

    @Override // androidx.loader.content.Loader
    protected void onStartLoading() {
        ArrayList r3 = this.f63137g;
        if (r3 == null) goto L6;
        a(r3);
    L6:
        if (takeContentChanged() == false) goto L8;
    L9:
        forceLoad();
    L10:
        e();
        return;
    L8:
        if (this.f63137g != null) goto L10;
        goto L9
    }

    @Override // androidx.loader.content.Loader
    protected void onStopLoading() {
        cancelLoad();
    }
}
