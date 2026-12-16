package com.rocks.music;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR,\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/rocks/music/VideoFolderCache;", "Ljava/io/Serializable;", "<init>", "()V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)V", "", "Lcom/malmstein/fenster/model/VideoFolderinfo;", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)V", "list", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoFolderCache implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f61916b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f61917a;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/rocks/music/VideoFolderCache$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/rocks/music/VideoFolderCache;", "a", "(Landroid/content/Context;)Lcom/rocks/music/VideoFolderCache;", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final VideoFolderCache a(Context r5) {
        L26:
            return null;
        L4:
            if (r5 == null) goto L6;
            File r6 = r5.getFilesDir();     // Catch: Throwable -> L26
        L7:
            File r3 = new File(r6, "video_folders_cache.dat");     // Catch: Throwable -> L26
            if (r3.exists() == true) goto L29;
            VideoFolderCache r4 = null;
        L23:
            if (r4 != null) goto L33;
            return new VideoFolderCache();
        L33:
            return r4;
        L29:
            FileInputStream r7 = new FileInputStream(r3);     // Catch: IOException -> L16 ClassNotFoundException -> L18 Throwable -> L26
            ObjectInputStream r8 = new ObjectInputStream(r7);     // Catch: IOException -> L16 ClassNotFoundException -> L18 Throwable -> L26
            Object r9 = r8.readObject();     // Catch: IOException -> L16 ClassNotFoundException -> L18 Throwable -> L26
            Intrinsics.f(r9, "null cannot be cast to non-null type com.rocks.music.VideoFolderCache");     // Catch: IOException -> L16 ClassNotFoundException -> L18 Throwable -> L26
            r4 = (VideoFolderCache) r9;     // Catch: IOException -> L16 ClassNotFoundException -> L18 Throwable -> L26
        L31:
            r8.close();     // Catch: IOException -> L12 ClassNotFoundException -> L14 Throwable -> L26
            r7.close();     // Catch: IOException -> L12 ClassNotFoundException -> L14 Throwable -> L26
        L12:
            e = e;
        L20:
            e.printStackTrace();     // Catch: Throwable -> L26
        L14:
            e = e;
        L21:
            e.printStackTrace();     // Catch: Throwable -> L26
        L16:
            e = e;
            r4 = null;
        L18:
            e = e;
            r4 = null;
            goto L21
        L6:
            r6 = null;
            goto L7
        }

        private Companion() {
        }
    }

    static {
        f61916b = new Companion(null);
    }

    public VideoFolderCache() {
    }

    public static final VideoFolderCache f(Context r3) {
        return f61916b.a(r3);
    }

    public final List d() {
        return this.f61917a;
    }

    public final void g(Context r3) {
    L5:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (r3 == null) goto L7;
        File r4 = r3.getFilesDir();     // Catch: IOException -> L5
    L8:
        FileOutputStream r5 = new FileOutputStream(new File(r4, "video_folders_cache.dat"));     // Catch: IOException -> L5
        ObjectOutputStream r6 = new ObjectOutputStream(r5);     // Catch: IOException -> L5
        r6.writeObject(this);     // Catch: IOException -> L5
        r6.close();     // Catch: IOException -> L5
        r5.close();     // Catch: IOException -> L5
        return;
    L7:
        r4 = null;
        goto L8
    }

    public final void h(List r3) {
        this.f61917a = r3;
    }
}
