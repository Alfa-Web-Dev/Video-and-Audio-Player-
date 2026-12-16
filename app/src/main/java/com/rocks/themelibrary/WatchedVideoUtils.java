package com.rocks.themelibrary;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fR6\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/rocks/themelibrary/WatchedVideoUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Ljava/util/HashMap;", "a", "", "c", "(Landroid/content/Context;)V", "Ljava/util/HashMap;", "watchedVideos", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WatchedVideoUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WatchedVideoUtils f75256a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap f75257b;

    static {
        f75256a = new WatchedVideoUtils();
    }

    private WatchedVideoUtils() {
    }

    private final HashMap b(Context r5) {
        File r3 = new File(r5.getFilesDir(), "watched_videos.dat");
        HashMap r4 = null;
        if (r3.exists() == true) goto L16;
    L15:
        return r4;
    L16:
        FileInputStream r6 = new FileInputStream(r3);     // Catch: IOException -> L7 ClassNotFoundException -> L9
        ObjectInputStream r7 = new ObjectInputStream(r6);     // Catch: IOException -> L7 ClassNotFoundException -> L9
        Object r8 = r7.readObject();     // Catch: IOException -> L7 ClassNotFoundException -> L9
        if ((r8 instanceof HashMap) == false) goto L11;
        r4 = (HashMap) r8;     // Catch: IOException -> L7 ClassNotFoundException -> L9
    L11:
        r7.close();     // Catch: IOException -> L7 ClassNotFoundException -> L9
        r6.close();     // Catch: IOException -> L7 ClassNotFoundException -> L9
        return r4;
    L7:
        e = move-exception;
        e.printStackTrace();
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L15
    }

    public final HashMap a(Context r3) {
        Intrinsics.h(r3, "context");
        if (f75257b != null) goto L6;
        f75257b = b(r3);
    L6:
        if (f75257b != null) goto L8;
        f75257b = new HashMap();
    L8:
        HashMap r4 = f75257b;
        if (r4 == null) goto L11;
        return r4;
    L11:
        return new HashMap();
    }

    public final void c(Context r3) {
        if (r3 == null) goto L8;
        FileOutputStream r4 = new FileOutputStream(new File(r3.getFilesDir(), "watched_videos.dat"));     // Catch: Throwable -> L5
        ObjectOutputStream r5 = new ObjectOutputStream(r4);     // Catch: Throwable -> L5
        r5.writeObject(f75257b);     // Catch: Throwable -> L5
        r5.close();     // Catch: Throwable -> L5
        r4.close();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }
}
