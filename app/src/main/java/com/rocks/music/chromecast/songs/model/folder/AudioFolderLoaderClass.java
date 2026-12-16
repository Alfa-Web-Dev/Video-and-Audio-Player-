package com.rocks.music.chromecast.songs.model.folder;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import android.util.SparseArray;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0086@¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010 \u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001b¨\u0006!"}, d2 = {"Lcom/rocks/music/chromecast/songs/model/folder/AudioFolderLoaderClass;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/util/ArrayList;", "Lcom/rocks/music/chromecast/songs/model/folder/SongFoldersDataClass;", "Lkotlin/collections/ArrayList;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "contentUri", "c", "(Landroid/net/Uri;)Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "Landroid/content/Context;", "", "Z", "androidX", "", "", "[Ljava/lang/String;", "PROJECTION_BUCKET", "PROJECTION_BUCKET_Q", "e", "Ljava/lang/String;", "selection", "f", "selection_Q", "g", "sortOrder", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioFolderLoaderClass {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f62448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f62449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f62450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f62451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f62452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f62453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f62454g;

    public AudioFolderLoaderClass(Context r9) {
        Intrinsics.h(r9, "context");
        this.f62448a = r9;
        this.f62450c = new String[]{" DISTINCT _id, COUNT(_data) AS totalFiles", "media_type", "_id", "parent", "_data", "_display_name", "count()"};
        this.f62451d = new String[]{"bucket_id", "media_type", "_id", "parent", "_data"};
        this.f62452e = "media_type = 2) GROUP BY (parent";
        this.f62453f = "media_type = 2 AND _size>0";
        this.f62454g = "_display_name ASC";
        if (Build.VERSION.SDK_INT < 29) goto L6;
        this.f62449b = true;
        return;
    }

    public static final /* synthetic */ Object a(AudioFolderLoaderClass r3, Continuation r4) {
        return r3.d(r4);
    }

    private final ArrayList c(Uri r23) {
        ArrayList r3 = new ArrayList();
    L7:
        e = move-exception;
        Log.d("castdata", "query: " + e.getMessage());
        return r3;
    L4:
        if (this.f62449b == false) goto L9;
        Cursor r4 = this.f62448a.getContentResolver().query(r23, this.f62451d, this.f62453f, null, this.f62454g);     // Catch: Exception -> L7
    L6:
        Cursor r5 = r4;
        if (r5 == null) goto L43;
        SparseArray r6 = new SparseArray();
        int r7 = r5.getColumnIndexOrThrow("_id");     // Catch: Throwable -> L20
        int r8 = r5.getColumnIndexOrThrow("_data");     // Catch: Throwable -> L20
        if (r5.moveToFirst() == true) goto L48;
    L34:
        r5.close();
        if (this.f62449b == false) goto L43;
        if (r6.size() <= 0) goto L43;
        int r9 = r6.size();
        int r10 = 0;
    L39:
        if (r10 >= r9) goto L43;
        Object r11 = r6.valueAt(r10);
        Intrinsics.f(r11, "null cannot be cast to non-null type com.rocks.music.chromecast.songs.model.folder.SongFoldersDataClass");
        r3.add((SongFoldersDataClass) r11);
        r10 = r10 + 1;
    L48:
        if (this.f62449b == false) goto L29;
        int r12 = r5.getColumnIndex("bucket_id");     // Catch: Throwable -> L20 Exception -> L22
        int r13 = -1;
        if (r12 == (-1)) goto L24;
        r13 = r5.getInt(r12);     // Catch: Throwable -> L20 Exception -> L22
    L25:
        SongFoldersDataClass r14 = (SongFoldersDataClass) r6.get(r13);     // Catch: Throwable -> L20 Exception -> L22
        if (r14 != null) goto L28;
        SongFoldersDataClass r15 = new SongFoldersDataClass(null, null, null, 0, 0, false, null, null, 255, null);     // Catch: Throwable -> L20 Exception -> L22
        r15.f(r5.getString(r7));     // Catch: Throwable -> L20 Exception -> L22
        r15.g(r5.getString(r8));     // Catch: Throwable -> L20 Exception -> L22
        File r16 = new File(r5.getString(r8));     // Catch: Throwable -> L20 Exception -> L22
        r15.d(r16.getParentFile().getName());     // Catch: Throwable -> L20 Exception -> L22
        r15.e(r16.getParentFile().getPath());     // Catch: Throwable -> L20 Exception -> L22
        r15.h(1);     // Catch: Throwable -> L20 Exception -> L22
        r6.append(r13, r15);     // Catch: Throwable -> L20 Exception -> L22
    L33:
        if (r5.moveToNext() == true) goto L48;
    L28:
        r14.h(r14.c() + 1);     // Catch: Throwable -> L20 Exception -> L22
        goto L33
    L24:
        Log.e("CursorError", "Column BUCKET_ID not found in cursor");     // Catch: Throwable -> L20 Exception -> L22
        goto L25
    L29:
        SongFoldersDataClass r17 = new SongFoldersDataClass(null, null, null, 0, 0, false, null, null, 255, null);     // Catch: Throwable -> L20 Exception -> L22
        r17.f(r5.getString(r7));     // Catch: Throwable -> L20 Exception -> L22
        r17.g(r5.getString(r8));     // Catch: Throwable -> L20 Exception -> L22
        File r18 = new File(r5.getString(r8));     // Catch: Throwable -> L20 Exception -> L22
        r17.d(r18.getParentFile().getName());     // Catch: Throwable -> L20 Exception -> L22
        r17.e(r18.getParentFile().getPath());     // Catch: Throwable -> L20 Exception -> L22
        r17.h(r5.getInt(r5.getColumnIndexOrThrow("count()")));     // Catch: Throwable -> L20 Exception -> L22
        r3.add(r17);     // Catch: Throwable -> L20 Exception -> L22
        goto L33
    L22:
        e = move-exception;
        Log.d("castdata", "Error in Audio folder" + e.getMessage());     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        r5.close();
        throw th;
    L43:
        return r3;
    L9:
        r4 = this.f62448a.getContentResolver().query(r23, this.f62450c, this.f62452e, null, this.f62454g);     // Catch: Exception -> L7
        goto L6
    }

    private final Object d(Continuation r3) {
        Uri r4 = MediaStore.Files.getContentUri("external");
        Intrinsics.g(r4, "getContentUri(...)");
        return c(r4);
    }

    public final Object b(Continuation r4) {
        return BuildersKt.g(Dispatchers.b(), new AudioFolderLoaderClass$loadSongs$2(this, null), r4);
    }
}
